package tunes

class StandardTune : Tune {
    private val mutableNotes = mutableListOf<Note>()
    override val notes: List<Note>
        get() = mutableNotes.toList()

    override fun addNote(note: Note) {
        mutableNotes.add(note)
    }
}
