package com.music.bitchord.data.stats

import java.io.File
import java.io.IOException
import java.nio.file.AtomicMoveNotSupportedException
import java.nio.file.Files
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AtomicBucketFileTest {
    @Test
    fun successfulReplacementNotifiesOnlyAfterNewContentsAreInstalled() {
        val directory = Files.createTempDirectory("jmt-bucket-write").toFile()
        try {
            val target = File(directory, "2026-12.json").apply { writeText("old bucket") }
            var notifiedAfterInstall = false

            writeTextAtomically(
                target = target,
                content = "new bucket",
                onPersisted = {
                    notifiedAfterInstall = target.readText() == "new bucket"
                },
            )

            assertEquals("new bucket", target.readText())
            assertTrue(notifiedAfterInstall)
            assertEquals(1, directory.listFiles()?.size)
        } finally {
            directory.deleteRecursively()
        }
    }

    @Test
    fun failedReplacementPreservesPreviousBucketAndDoesNotNotify() {
        val directory = Files.createTempDirectory("jmt-bucket-failure").toFile()
        try {
            val target = File(directory, "2026-12.json").apply { writeText("known-good bucket") }
            var notified = false
            var failed = false

            try {
                writeTextAtomically(
                    target = target,
                    content = "replacement bucket",
                    onPersisted = { notified = true },
                    move = { _, _ -> throw IOException("simulated replacement failure") },
                )
            } catch (_: IOException) {
                failed = true
            }

            assertTrue(failed)
            assertEquals("known-good bucket", target.readText())
            assertFalse(notified)
            assertEquals(1, directory.listFiles()?.size)
        } finally {
            directory.deleteRecursively()
        }
    }

    @Test
    fun unsupportedAtomicReplacementPreservesPreviousBucketAndDoesNotNotify() {
        val directory = Files.createTempDirectory("jmt-bucket-unsupported").toFile()
        try {
            val target = File(directory, "2026-12.json").apply { writeText("known-good bucket") }
            var notified = false
            var failed = false

            try {
                writeTextAtomically(
                    target = target,
                    content = "replacement bucket",
                    onPersisted = { notified = true },
                    move = { temporary, destination ->
                        throw AtomicMoveNotSupportedException(
                            temporary.path,
                            destination.path,
                            "simulated filesystem without atomic replacement",
                        )
                    },
                )
            } catch (_: AtomicMoveNotSupportedException) {
                failed = true
            }

            assertTrue(failed)
            assertEquals("known-good bucket", target.readText())
            assertFalse(notified)
            assertEquals(1, directory.listFiles()?.size)
        } finally {
            directory.deleteRecursively()
        }
    }
}
