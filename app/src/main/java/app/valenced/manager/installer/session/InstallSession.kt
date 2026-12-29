package app.valenced.manager.installer.session

import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import androidx.core.content.ContextCompat
import app.valenced.manager.BuildConfig
import app.valenced.manager.installer.step.StepRunner
import app.valenced.manager.utils.DiscordVersion

object InstallSession {

    @Volatile
    private var runner: StepRunner? = null

    @Volatile
    var startedAtMillis: Long = 0
        private set

    /** True while Android's package installer still owes a result, so the notification must outlive the runner */
    @Volatile
    var packageInstallPending: Boolean = false
        internal set

    const val ACTION_CANCEL = "${BuildConfig.APPLICATION_ID}.installer.CANCEL"
    const val ACTION_INSTALL_AGAIN = "${BuildConfig.APPLICATION_ID}.installer.INSTALL_AGAIN"

    @Synchronized
    fun start(context: Context, discordVersion: DiscordVersion): StepRunner {
        runner?.takeUnless { it.completed }?.let { return it }

        startedAtMillis = System.currentTimeMillis()
        packageInstallPending = false

        // Post at the button press so the notification is already in the shade when the service comes up
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.cancel(InstallNotifications.ID_PENDING)
        manager.notify(InstallNotifications.ID_PROGRESS, InstallNotifications.buildProgress(context, discordVersion, runner = null))

        return StepRunner(discordVersion).also {
            runner = it
            ContextCompat.startForegroundService(context, Intent(context, InstallForegroundService::class.java))
        }
    }

    fun currentRunner() = runner

    fun cancel(context: Context) {
        context.startService(Intent(context, InstallForegroundService::class.java).setAction(ACTION_CANCEL))
    }
}
