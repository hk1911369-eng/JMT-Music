package com.music.bitchord.data.stats

import java.io.File
import java.io.IOException
import java.nio.file.Files
import java.nio.file.StandardCopyOption

/**
 * Replace a persisted listening bucket without deleting the previous copy first.
 *
 * The temporary file is created beside the destination so the rename stays on
 * the same filesystem. If an atomic replacement is unavailable or fails, the
 * old destination is left untouched and [onPersisted] is not invoked.
 */
internal fun writeTextAtomically(
    target: File,
    content: String,
    onPersisted: () -> Unit,
    move: (File, File) -> Unit = ::replaceFile,
) {
    val parent = target.absoluteFile.parentFile
        ?: throw IOException("Listening bucket has no parent directory: $target")
    if (!parent.isDirectory && !parent.mkdirs() && !parent.isDirectory) {
        throw IOException("Could not create listening bucket directory: $parent")
    }

    val temporary = File.createTempFile("${target.name}.", ".tmp", parent)
    try {
        temporary.writeText(content, Charsets.UTF_8)
        move(temporary, target)
        onPersisted()
    } finally {
        if (temporary.exists()) temporary.delete()
    }
}

/**
 * Fail closed when the filesystem cannot atomically replace the destination.
 *
 * A non-atomic REPLACE_EXISTING fallback can leave the target in an undefined
 * state if the move fails, so preserving the previous listening history takes
 * priority over completing a write on filesystems without atomic replacement.
 */
private fun replaceFile(temporary: File, target: File) {
    Files.move(
        temporary.toPath(),
        target.toPath(),
        StandardCopyOption.ATOMIC_MOVE,
        StandardCopyOption.REPLACE_EXISTING,
    )
}
