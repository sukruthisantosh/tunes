package tunes

//class TransposedTune(
//    private val targetTune: Tune,
//    private val pitchOffset: Int,
//) : Tune {
//    fun transposeNotePitch(
//        note: Note,
//        flag: Boolean = true,
//    ): Note {
//        var transposedPitch = 0
//        if (flag == true) {
//            transposedPitch = note.pitch + pitchOffset
//        }
//        if (flag == false) {
//            transposedPitch = note.pitch - pitchOffset
//        }
//        if (transposedPitch < 0) {
//            transposedPitch = 0
//        }
//        if (transposedPitch > 200) {
//            transposedPitch = 200
//        }
//        return Note(transposedPitch, note.duration)
//    }
//
//    override val notes: List<Note>
//        get() = targetTune.notes.map { transposeNotePitch(it) }
//
//    override val totalDuration: Double
//        get() = targetTune.totalDuration
//
//    override fun addNote(note: Note) {
//        val transposedNote = transposeNotePitch(note, false)
//        targetTune.addNote(transposedNote)
//    }
//
//    override fun iterator(): Iterator<Note> {
//        return super.iterator()
//    }
//}

class TransposedTune(
    private val targetTune: Tune,
    private val pitchOffset: Int,
) : Tune {
    fun transposeNotePitch(
        note: Note): Note {
        var transposedPitch = 0
        transposedPitch = note.pitch + pitchOffset

        if (transposedPitch < 0) {
            transposedPitch = 0
        }
        if (transposedPitch > 200) {
            transposedPitch = 200
        }
        return Note(transposedPitch, note.duration)
    }

    override val notes: List<Note>
        get() = targetTune.notes.map { transposeNotePitch(it) }

    override fun addNote(note: Note) {
        var tPitch = 0
        tPitch = note.pitch - pitchOffset
        if (tPitch > 200) {
            tPitch = 200
        }
        if (tPitch < 0) {
            tPitch = 0
        }
        targetTune.addNote(Note(tPitch, note.duration))
    }

    override fun iterator(): Iterator<Note> {
        return super.iterator()
    }
}
