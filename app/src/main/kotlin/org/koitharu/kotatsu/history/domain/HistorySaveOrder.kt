package org.koitharu.kotatsu.history.domain

import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.util.concurrent.atomic.AtomicLong
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HistorySaveOrder @Inject constructor() {
    private val counter = AtomicLong()
    private val mutex = Mutex()
    private val written = HashMap<Long, Long>()

    fun next(): Long = counter.incrementAndGet()

    suspend fun runIfLatest(mangaId: Long, sequence: Long, block: suspend () -> Unit): Boolean = mutex.withLock {
        if (sequence <= (written[mangaId] ?: 0L)) return@withLock false
        block()
        written[mangaId] = sequence
        true
    }
}
