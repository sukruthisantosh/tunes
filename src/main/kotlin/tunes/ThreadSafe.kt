package tunes

import java.util.concurrent.locks.Lock
import java.util.concurrent.locks.ReentrantLock
import kotlin.concurrent.withLock

class ThreadSafe(private val targetTune: Tune) : Tune {
    val lock: Lock = ReentrantLock()

    override val notes: List<Note>
        get() {
            lock.withLock {
                return targetTune.notes
            }
        }

    override fun addNote(note: Note) {
        lock.withLock {
            targetTune.addNote(note)
        }
    }

    override val totalDuration: Double
        get() {
            lock.withLock {
                return targetTune.totalDuration
            }
        }
}

class Composer(val targetTune: Tune, val notes: List<Note>) : Runnable {
    override fun run() {
        for (note in notes) {
            targetTune.addNote(note)
        }
    }

}
