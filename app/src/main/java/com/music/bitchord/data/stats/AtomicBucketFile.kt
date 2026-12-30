package com.music.bitchord.data.stats

import java.io.File
import java.io.IOException
import java.nio.file.AtomicMoveNotSupportedException
import java.nio.file.Files
import java.nio.file.StandardCopyOption

/**
 * Replace a persisted listening bucket without deleting the previous copy first.
 *
 * The temporary file is created beside the destination so the rename stays on
 * the same filesystem. If replacement fails, the old destination remains
 * untouched and [onPersisted] is not invoked.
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

/** Prefer a same-filesystem atomic replacement; never pre-delete [target]. */
private fun replaceFile(temporary: File, target: File) {
    try {
        Files.move(
            temporary.toPath(),
            target.toPath(),
            StandardCopyOption.ATOMIC_MOVE,
            StandardCopyOption.REPLACE_EXISTING,
        )
    } catch (_: AtomicMoveNotSupportedException) {
        // This fallback still asks the filesystem to replace in one move. It
        // does not remove the old file before attempting the replacement.
        Files.move(temporary.toPath(), target.toPath(), StandardCopyOption.REPLACE_EXISTING)
    }
}
