package app.valenced.manager.installer.session

import android.annotation.SuppressLint
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageInstaller.SessionParams
import android.content.pm.PackageManager
import android.os.Build
import app.valenced.manager.installer.Installer
import kotlinx.coroutines.CompletableDeferred
import java.io.File

internal class SessionInstaller(private val context: Context) : Installer {

    private val packageManager: PackageManager = context.packageManager

    override suspend fun installApks(silent: Boolean, vararg apks: File) {
        val params = SessionParams(SessionParams.MODE_FULL_INSTALL).apply {
            if (Build.VERSION.SDK_INT >= 31) {
                setInstallScenario(PackageManager.INSTALL_SCENARIO_FAST)

                if (silent) {
                    setRequireUserAction(SessionParams.USER_ACTION_NOT_REQUIRED)
                }
            }
        }

        val packageInstaller = packageManager.packageInstaller
        val sessionId = packageInstaller.createSession(params)
        val session = packageInstaller.openSession(sessionId)

        apks.forEach { apk ->
            session.openWrite(apk.name, 0, apk.length()).use {
                it.write(apk.readBytes())
                session.fsync(it)
            }
        }

        val callbackIntent = Intent(context, InstallService::class.java).apply {
            action = "valenced.actions.ACTION_INSTALL"
            putExtra(InstallService.EXTRA_SESSION_ID, sessionId)
        }

        @SuppressLint("UnspecifiedImmutableFlag")
        val contentIntent = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            PendingIntent.getService(context, sessionId, callbackIntent, PendingIntent.FLAG_MUTABLE)
        } else {
            PendingIntent.getService(context, sessionId, callbackIntent, 0)
        }

        val result = CompletableDeferred<InstallResult>()
        InstallResultReceiver.set(sessionId, result)
        try {
            session.commit(contentIntent.intentSender)
            session.close()

            when (val outcome = result.await()) {
                is InstallResult.Success -> return
                is InstallResult.Failure -> throw RuntimeException(outcome.message)
            }
        } finally {
            InstallResultReceiver.clear(sessionId, result)
        }
    }
}

internal sealed interface InstallResult {
    data object Success : InstallResult
    data class Failure(val message: String) : InstallResult
}

internal object InstallResultReceiver {
    private val pending = mutableMapOf<Int, CompletableDeferred<InstallResult>>()

    @Synchronized
    fun set(sessionId: Int, result: CompletableDeferred<InstallResult>) {
        pending[sessionId] = result
    }

    @Synchronized
    fun clear(sessionId: Int, result: CompletableDeferred<InstallResult>) {
        if (pending[sessionId] === result) pending.remove(sessionId)
    }

    fun complete(sessionId: Int, result: InstallResult) {
        val current = synchronized(this) { pending[sessionId] }
        current?.complete(result)
    }
}
