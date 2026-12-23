package app.valenced.manager.installer.util

import app.reseam.sdk.Abi

fun toReseamAbi(abi: String): Abi? = when (abi) {
    "armeabi-v7a" -> Abi.ARMEABI_V7A
    "arm64-v8a" -> Abi.ARM64_V8A
    "x86" -> Abi.X86
    "x86_64" -> Abi.X86_64
    else -> null
}
