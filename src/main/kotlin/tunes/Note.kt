package tunes

import java.lang.StringBuilder
import java.util.Objects

class Note(val pitch: Int, val duration: Double) {
    init {
        if (pitch !in 0..200 || duration <= 0.0 || duration > 64.0) {
            throw IllegalArgumentException()
        }
    }

    val inOctaveMapping =
        mapOf<Int, String>(
            Pair(0, "C"),
            Pair(1, "C#"),
            Pair(2, "D"),
            Pair(3, "D#"),
            Pair(4, "E"),
            Pair(5, "F"),
            Pair(6, "F#"),
            Pair(7, "G"),
            Pair(8, "G#"),
            Pair(9, "A"),
            Pair(10, "A#"),
            Pair(11, "B"),
        )

    override fun equals(other: Any?): Boolean {
        if (other !is Note) {
            return false
        }
        if (this.pitch == other.pitch && this.duration == other.duration) {
            return true
        }
        return false
    }

    override fun hashCode(): Int {
        return Objects.hash(pitch, duration)
    }

    override fun toString(): String {
        val sb = StringBuilder()
        for (entry in inOctaveMapping) {
            val octave = pitch / 12
            if (pitch % 12 == entry.key) {
                sb.append(entry.value, octave, "($duration)")
            }
        }
        return sb.toString()
    }

    fun hasNoteAbove(): Boolean {
        if (this.pitch != 200) {
            return true
        }
        return false
    }

    fun hasNoteBelow(): Boolean {
        if (this.pitch != 0) {
            return true
        }
        return false
    }

    fun noteAbove(): Note {
        return Note(this.pitch + 1, this.duration)
    }

    fun noteBelow(): Note {
        return Note(this.pitch - 1, this.duration)
    }
}

fun main() {
    val note = Note(3, 11.0)
}
