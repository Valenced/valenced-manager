package app.valenced.manager.installer.util

import android.content.Context
import app.reseam.sdk.SigningIdentity
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

/**
 * The key patched apps are signed with. Android only installs an update signed with the same key,
 * so the patcher creates it on first use and it is kept.
 */
object Signer : KoinComponent {
    private val context by inject<Context>()

    val keyFiles: SigningIdentity by lazy {
        SigningIdentity.Files(
            key = context.filesDir.resolve("signing.pk8").absolutePath,
            cert = context.filesDir.resolve("signing.der").absolutePath,
        )
    }
}
