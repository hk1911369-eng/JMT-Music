package com.music.bitchord.data.stats

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class PendingBucketWritesTest {
    @Test
    fun failedSnapshotRemainsPendingUntilPersistenceIsConfirmed() {
        val pending = PendingBucketWrites<String>()
        val snapshot = pending.enqueue("2027-01", "snapshot")

        // A failed write deliberately does not call markPersisted.
        assertSame(snapshot, pending.current("2027-01"))
        assertEquals(listOf("2027-01"), pending.keys())

        assertTrue(pending.markPersisted(snapshot))
        assertNull(pending.current("2027-01"))
    }

    @Test
    fun newerSnapshotCannotBeRemovedByOlderWriteCompletion() {
        val pending = PendingBucketWrites<String>()
        val older = pending.enqueue("2027-01", "older")
        val newer = pending.enqueue("2027-01", "newer")

        assertFalse(pending.markPersisted(older))
        assertSame(newer, pending.current("2027-01"))
        assertTrue(pending.markPersisted(newer))
        assertNull(pending.current("2027-01"))
    }

    @Test
    fun restoreInvalidatesQueuedSnapshots() {
        val pending = PendingBucketWrites<String>()
        val beforeRestore = pending.enqueue("2027-01", "pre-restore")

        pending.clear()

        assertFalse(pending.isCurrent(beforeRestore))
        assertFalse(pending.markPersisted(beforeRestore))
        assertNull(pending.current("2027-01"))
    }

    @Test
    fun differentMonthsRemainPendingIndependently() {
        val pending = PendingBucketWrites<String>()
        val january = pending.enqueue("2027-01", "jan")
        val february = pending.enqueue("2027-02", "feb")

        assertEquals(listOf("2027-01", "2027-02"), pending.keys())
        assertTrue(pending.markPersisted(january))
        assertSame(february, pending.current("2027-02"))
    }
}
