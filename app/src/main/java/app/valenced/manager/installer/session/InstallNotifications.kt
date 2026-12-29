package app.valenced.manager.installer.session

import android.app.Notification
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import app.valenced.manager.R
import app.valenced.manager.installer.step.Step
import app.valenced.manager.installer.step.StepGroup
import app.valenced.manager.installer.step.StepRunner
import app.valenced.manager.ui.activity.MainActivity
import app.valenced.manager.utils.Channels
import app.valenced.manager.utils.DiscordVersion
import app.valenced.manager.utils.Intents
import kotlin.math.roundToInt

/** Every notification the install flow posts, so the service can hand its ongoing one over to a regular one without it leaving the shade */
object InstallNotifications {

    const val ID_PROGRESS = 4010
    const val ID_PENDING = 4011

    fun buildProgress(context: Context, version: DiscordVersion, runner: StepRunner?): Notification {
        val step = runner?.currentStep
        val builder = NotificationCompat.Builder(context, Channels.INSTALL)
            .setSmallIcon(R.drawable.ic_discord_icon)
            .setContentTitle(context.getString(R.string.notification_install_title))
            .setContentText(contentText(context, step))
            .setContentIntent(mainIntent(context, version))
            .setWhen(runner?.currentStepStartedAtMillis?.takeIf { it > 0 } ?: InstallSession.startedAtMillis)
            .setUsesChronometer(true)
            .setOngoing(runner != null) // false only for the placeholder posted at the button press
            .setOnlyAlertOnce(true)
            .setCategory(NotificationCompat.CATEGORY_PROGRESS)

        step?.group?.let { builder.setSubText(context.getString(it.nameRes)) }

        if (runner != null) {
            val index = runner.steps.indexOfFirst { it === step }
            if (index >= 0) builder.setContentInfo("${index + 1}/${runner.steps.size}")
        }

        val progress = step?.progress
        if (progress != null) builder.setProgress(100, (progress * 100).roundToInt(), false)
        else builder.setProgress(0, 0, true)

        return builder.build()
    }

    /** Runner done, package installer still pending: the body only opens the app (navigating would restart the install), the action re-commits the APKs */
    fun buildPending(context: Context, text: String): Notification =
        NotificationCompat.Builder(context, Channels.INSTALL)
            .setSmallIcon(R.drawable.ic_discord_icon)
            .setContentTitle(context.getString(R.string.notification_install_title))
            .setContentText(text)
            .setContentIntent(mainIntent(context, null))
            .addAction(R.drawable.ic_discord_icon, context.getString(R.string.notification_install_action), installAction(context))
            .setAutoCancel(true)
            .setOnlyAlertOnce(true)
            .setCategory(NotificationCompat.CATEGORY_STATUS)
            .build()

    /**
     * Opens MainActivity; with a version CLEAR_TOP recreates the activity so onCreate routes
     * to the installer, without one SINGLE_TOP keeps whatever screen the user is on
     */
    private fun mainIntent(context: Context, version: DiscordVersion?): PendingIntent {
        val intent = Intent(context, MainActivity::class.java).apply {
            if (version != null) {
                action = Intents.Actions.INSTALL
                putExtra(Intents.Extras.VERSION, version.toVersionCode())
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            } else {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP
            }
        }
        return PendingIntent.getActivity(context, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
    }

    private fun installAction(context: Context): PendingIntent {
        val intent = Intent(context, InstallForegroundService::class.java).setAction(InstallSession.ACTION_INSTALL_AGAIN)
        return PendingIntent.getForegroundService(context, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
    }

    private fun contentText(context: Context, step: Step?): String {
        if (step == null) return context.getString(R.string.notification_install_preparing)
        if (step.group == StepGroup.PATCHING) {
            val detail = step.detail ?: return context.getString(R.string.notification_install_patching)
            return context.getString(R.string.notification_install_patching_phase, detail)
        }
        val name = context.getString(step.nameRes)
        val progress = step.progress ?: return name
        return context.getString(R.string.notification_install_progress_percent, name, (progress * 100).roundToInt())
    }
}
