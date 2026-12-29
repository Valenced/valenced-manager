package app.valenced.manager.installer.session

import android.app.Notification
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import android.util.Log
import app.valenced.manager.R
import app.valenced.manager.domain.manager.PathManager
import app.valenced.manager.installer.step.StepRunner
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.job
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class InstallForegroundService : Service(), KoinComponent {

    private val paths: PathManager by inject()
    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    private var installJob: Job? = null

    /** Runner this service owns; a stale install must not tear down its replacement's notification */
    private var runningRunner: StepRunner? = null

    /** Notification currently attached to the foreground service */
    private var attached: Pair<Int, Notification>? = null

    @Volatile
    private var lastNotifiedAtMillis = 0L

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            InstallSession.ACTION_CANCEL -> {
                val job = installJob
                val runner = runningRunner
                serviceScope.launch {
                    job?.cancelAndJoin()
                    if (runningRunner === runner) {
                        releaseOwnership()
                        stopForeground(STOP_FOREGROUND_REMOVE)
                        attached = null
                    }
                    if (installJob == null) stopSelf() // the job's teardown may have stopped us already
                }
                return START_NOT_STICKY
            }

            InstallSession.ACTION_INSTALL_AGAIN -> {
                startInstallAgain()
                return START_NOT_STICKY
            }
        }

        val runner = InstallSession.currentRunner() ?: run {
            // Nothing to run, drop the placeholder posted at the button press
            (getSystemService(NOTIFICATION_SERVICE) as NotificationManager).cancel(InstallNotifications.ID_PROGRESS)
            stopSelf(startId)
            return START_NOT_STICKY
        }

        val previousRunner = runningRunner
        val previousJob = installJob
        runningRunner = runner // claim before posting so a stale install can't remove our notification

        if (previousJob?.isActive == true && previousRunner === runner) {
            postNotification(runner, force = true) // already running, just refresh
            return START_NOT_STICKY
        }

        previousJob?.cancel() // don't let a winding-down install tear down this one
        postNotification(runner, force = true) // on screen before the first step runs

        runner.onChanged = { force -> serviceScope.launch { postNotification(runner, force) } }

        installJob = serviceScope.launch {
            val job = currentCoroutineContext().job
            try {
                withContext(Dispatchers.IO) { runner.runAll() }
            } finally {
                runner.onChanged = null
                if (runningRunner === runner && installJob === job) {
                    releaseOwnership()
                    stopForeground(STOP_FOREGROUND_REMOVE)
                    attached = null
                    if (InstallSession.packageInstallPending) {
                        (getSystemService(NOTIFICATION_SERVICE) as NotificationManager).notify(
                            InstallNotifications.ID_PENDING,
                            InstallNotifications.buildPending(this@InstallForegroundService, getString(R.string.notification_install_finishing)),
                        )
                    }
                    stopSelf() // not stopSelf(startId): a refresh start may have bumped the id
                }
            }
        }
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        InstallSession.currentRunner()?.onChanged = null
        serviceScope.cancel()
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun releaseOwnership() {
        runningRunner = null
        installJob = null
    }

    /** Re-commits the patched APKs, bringing Android's confirm dialog back if it was dismissed */
    private fun startInstallAgain() {
        if (installJob?.isActive == true) {
            // Another install owns this service; re-assert foreground for this start request
            attached?.let { startInForeground(it.first, it.second) }
            return
        }

        showForeground(InstallNotifications.ID_PENDING, InstallNotifications.buildPending(this, getString(R.string.notification_install_installing)))

        installJob = serviceScope.launch {
            val job = currentCoroutineContext().job
            try {
                val apks = withContext(Dispatchers.IO) {
                    paths.signedDir.listFiles()?.filter { it.extension.equals("apk", true) }.orEmpty()
                }
                if (apks.isEmpty()) error("No patched APKs left to install")

                withContext(Dispatchers.IO) {
                    // Re-arm: the flag doesn't survive a process restart, and a failed re-commit must keep the Install action working
                    InstallSession.packageInstallPending = true
                    SessionInstaller(this@InstallForegroundService).installApks(silent = false, *apks.toTypedArray())
                }
                detachForeground() // InstallService updates or removes the notification from here
            } catch (e: CancellationException) {
                throw e
            } catch (t: Throwable) {
                Log.e(TAG, "Re-committing the patched APKs failed", t)
                showForeground(
                    InstallNotifications.ID_PENDING,
                    InstallNotifications.buildPending(this@InstallForegroundService, getString(R.string.notification_install_failed)),
                )
                detachForeground()
            } finally {
                if (installJob === job) {
                    installJob = null
                    stopSelf()
                }
            }
        }
    }

    private fun startInForeground(id: Int, notification: Notification) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            startForeground(id, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC)
        } else {
            startForeground(id, notification)
        }
        attached = id to notification
    }

    /** Swaps the attached notification, dropping a different one first so only one install notification is ever on screen */
    private fun showForeground(id: Int, notification: Notification) {
        if (attached?.first?.equals(id) == false) stopForeground(STOP_FOREGROUND_REMOVE)
        startInForeground(id, notification)
    }

    /** Leaves the notification posted, no longer tied to the service */
    private fun detachForeground() {
        stopForeground(STOP_FOREGROUND_DETACH)
        attached = null
    }

    private fun postNotification(runner: StepRunner, force: Boolean) {
        // Progress arrives per chunk read while downloading; only redraw a few times a second
        if (!force && System.currentTimeMillis() - lastNotifiedAtMillis < PROGRESS_UPDATE_INTERVAL_MS) return
        val notification = InstallNotifications.buildProgress(this, runner.discordVersion, runner)
        if (force) showForeground(InstallNotifications.ID_PROGRESS, notification)
        else (getSystemService(NOTIFICATION_SERVICE) as NotificationManager).notify(InstallNotifications.ID_PROGRESS, notification)
        lastNotifiedAtMillis = System.currentTimeMillis()
    }

    private companion object {
        const val TAG = "InstallForegroundService"
        const val PROGRESS_UPDATE_INTERVAL_MS = 500L
    }
}
