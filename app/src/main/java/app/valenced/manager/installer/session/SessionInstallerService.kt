package app.valenced.manager.installer.session

import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.content.pm.PackageInstaller
import android.os.IBinder
import androidx.annotation.StringRes
import app.valenced.manager.R
import app.valenced.manager.ui.activity.MainActivity
import app.valenced.manager.utils.showToast

class InstallService : Service() {

    private val messages = mapOf(
        PackageInstaller.STATUS_FAILURE to R.string.install_fail_generic,
        PackageInstaller.STATUS_FAILURE_BLOCKED to R.string.install_fail_blocked,
        PackageInstaller.STATUS_FAILURE_INVALID to R.string.install_fail_invalid,
        PackageInstaller.STATUS_FAILURE_CONFLICT to R.string.install_fail_conflict,
        PackageInstaller.STATUS_FAILURE_STORAGE to R.string.install_fail_storage,
        PackageInstaller.STATUS_FAILURE_INCOMPATIBLE to R.string.install_fail_incompatible,
        8 /* STATUS_FAILURE_TIMEOUT (Added in Android 14) */ to R.string.install_fail_timeout
    )

    override fun onStartCommand(intent: Intent, flags: Int, startId: Int): Int {
        val isInstall = intent.action == "valenced.actions.ACTION_INSTALL"
        when (val statusCode = intent.getIntExtra(PackageInstaller.EXTRA_STATUS, -999)) {
            PackageInstaller.STATUS_PENDING_USER_ACTION -> {
                @Suppress("DEPRECATION") // No.
                val confirmationIntent = intent.getParcelableExtra<Intent>(Intent.EXTRA_INTENT)!!
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

                startActivity(confirmationIntent)
                if (isInstall) showPendingNotification(R.string.notification_install_prompt)
            }

            PackageInstaller.STATUS_SUCCESS -> if (isInstall) {
                showToast(R.string.installer_success)
                InstallSession.packageInstallPending = false
                (getSystemService(NOTIFICATION_SERVICE) as NotificationManager).cancel(InstallNotifications.ID_PENDING)
            }

            PackageInstaller.STATUS_FAILURE_ABORTED -> if (isInstall) {
                showToast(R.string.installer_aborted)
                showPendingNotification(R.string.notification_install_aborted)
            }

            else -> {
                if (isInstall) {
                    messages[statusCode]?.let(::showToast)
                    showPendingNotification(messages[statusCode] ?: R.string.notification_install_failed)

                    // Send error messages back to the activity for debugging (to be received by InstallerScreen)
                    startActivity(
                        Intent("valenced.actions.ACTION_INSTALL_FINISHED").apply {
                            setClass(this@InstallService, MainActivity::class.java)
                            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                            putExtra("valenced.extras.EXTRA_MESSAGE", intent.getStringExtra(PackageInstaller.EXTRA_STATUS_MESSAGE))
                        }
                    )
                }
            }
        }

        stopSelf()
        return START_NOT_STICKY
    }

    /** Keeps the install notification alive while Android's package installer is busy, so the Install action can bring the dialog back */
    private fun showPendingNotification(@StringRes text: Int) {
        if (!InstallSession.packageInstallPending) return
        (getSystemService(NOTIFICATION_SERVICE) as NotificationManager)
            .notify(InstallNotifications.ID_PENDING, InstallNotifications.buildPending(this, getString(text)))
    }

    override fun onBind(intent: Intent): IBinder? = null

}
