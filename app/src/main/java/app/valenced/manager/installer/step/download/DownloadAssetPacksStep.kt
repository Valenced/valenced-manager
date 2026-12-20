package app.valenced.manager.installer.step.download

import androidx.compose.runtime.Stable
import app.valenced.manager.R
import app.valenced.manager.installer.step.Step
import app.valenced.manager.installer.step.StepGroup
import app.valenced.manager.installer.step.StepRunner
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.util.zip.ZipEntry
import java.util.zip.ZipFile
import java.util.zip.ZipOutputStream

@Stable
class DownloadAssetPacksStep(
    private val dir: File,
    private val version: String,
) : Step() {

    override val group: StepGroup = StepGroup.DL
    override val nameRes: Int = R.string.step_dl_asset_packs

    override suspend fun run(runner: StepRunner) {
        // TODO: Download asset packs into dir/asset_packs/<pack>-<version>.apk
        val packs = resolveDownloadedPacks()
        if (packs.isEmpty()) return

        val baseApk = runner.getCompletedStep<DownloadBaseStep>().workingCopy
        withContext(Dispatchers.IO) {
            mergeAssetPacksIntoBase(baseApk, packs)
        }
    }

    private fun resolveDownloadedPacks(): List<Pair<String, File>> {
        val packsDir = dir.resolve(ASSET_PACKS_ROOT)
        if (!packsDir.isDirectory) return emptyList()

        val suffix = "-$version.apk"
        return packsDir.listFiles()
            ?.asSequence()
            ?.filter { it.isFile && it.length() > 0 && it.name.endsWith(suffix) }
            ?.map { it.name.removeSuffix(suffix) to it }
            ?.toList()
            ?: emptyList()
    }

    private fun mergeAssetPacksIntoBase(
        baseApk: File,
        packs: List<Pair<String, File>>,
    ) {
        val tmpApk = baseApk.resolveSibling("${baseApk.name}.assetpacks.tmp")
        val seenEntries = HashSet<String>()

        ZipOutputStream(tmpApk.outputStream().buffered()).use { zos ->
            ZipFile(baseApk).use { baseZip ->
                val entries = baseZip.entries()
                while (entries.hasMoreElements()) {
                    val entry = entries.nextElement()
                    if (entry.name.startsWith("$ASSETS_PREFIX$ASSET_PACKS_ROOT/")) continue
                    if (!seenEntries.add(entry.name)) continue

                    val copy = ZipEntry(entry.name)
                    if (entry.method == ZipEntry.STORED && entry.size >= 0 && entry.crc >= 0) {
                        copy.method = ZipEntry.STORED
                        copy.size = entry.size
                        copy.compressedSize = entry.compressedSize
                        copy.crc = entry.crc
                    } else {
                        copy.method = ZipEntry.DEFLATED
                    }

                    zos.putNextEntry(copy)
                    if (!entry.isDirectory) {
                        baseZip.getInputStream(entry).use { it.copyTo(zos) }
                    }
                    zos.closeEntry()
                }
            }

            for ((packName, packApk) in packs) {
                ZipFile(packApk).use { packZip ->
                    val entries = packZip.entries()
                    while (entries.hasMoreElements()) {
                        val entry = entries.nextElement()
                        if (entry.isDirectory || !entry.name.startsWith(ASSETS_PREFIX)) continue

                        val relPath = entry.name.removePrefix(ASSETS_PREFIX)
                        if (relPath.isEmpty()) continue

                        val targetName = "$ASSETS_PREFIX$ASSET_PACKS_ROOT/$packName/$relPath"
                        if (!seenEntries.add(targetName)) continue

                        val copy = ZipEntry(targetName).apply {
                            method = ZipEntry.DEFLATED
                        }
                        zos.putNextEntry(copy)
                        packZip.getInputStream(entry).use { it.copyTo(zos) }
                        zos.closeEntry()
                    }
                }
            }
        }

        if (baseApk.exists()) baseApk.delete()
        if (!tmpApk.renameTo(baseApk)) {
            tmpApk.copyTo(baseApk, overwrite = true)
            tmpApk.delete()
        }
    }

    private companion object {
        const val ASSETS_PREFIX = "assets/"
        const val ASSET_PACKS_ROOT = "asset_packs"
    }

}
