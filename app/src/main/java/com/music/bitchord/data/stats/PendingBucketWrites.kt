package com.music.bitchord.data.stats

/**
 * Keeps the newest snapshot for each month until its write is confirmed.
 *
 * A write attempt must call [markPersisted] only after the destination has
 * actually been replaced. Failed attempts therefore leave the snapshot
 * available for a later flush. Sequence numbers prevent completion of an older
 * in-flight write from removing a newer snapshot.
 */
internal class PendingBucketWrites<T> {
    internal data class Entry<T>(
        val key: String,
        val sequence: Long,
        val value: T,
    )

    private val pending = LinkedHashMap<String, Entry<T>>()
    private var nextSequence = 0L

    @Synchronized
    fun enqueue(key: String, value: T): Entry<T> =
        Entry(key, ++nextSequence, value).also { pending[key] = it }

    @Synchronized
    fun keys(): List<String> = pending.keys.toList()

    @Synchronized
    fun current(key: String): Entry<T>? = pending[key]

    @Synchronized
    fun isCurrent(entry: Entry<T>): Boolean =
        pending[entry.key]?.sequence == entry.sequence

    /** Removes only the exact snapshot that was successfully persisted. */
    @Synchronized
    fun markPersisted(entry: Entry<T>): Boolean {
        if (!isCurrent(entry)) return false
        pending.remove(entry.key)
        return true
    }

    /** Invalidates queued pre-restore writes. */
    @Synchronized
    fun clear() {
        pending.clear()
    }
}
