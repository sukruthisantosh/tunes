package tunes


import kotlin.test.Test
import kotlin.test.assertEquals




class Question5Tests {

    @Test
    fun concurrencyTest() {
        for (repeat in 1..20) {
            println("Repeat run $repeat")
            val composerNotes: List<MutableList<Note>> = (0 ..< 8).map { mutableListOf() }
            val expectedNotes: MutableSet<Note> = mutableSetOf()
            for (i in 0 until 20000) {
                (0 until 8).forEach {
                    val note = Note(i % 200, ((i % 4) * it + 1).toDouble())
                    composerNotes[it].add(note)
                    expectedNotes.add(note)
                }
            }

            val tune = ThreadSafe(StandardTune()) // Create a ThreadSafeTune

            // Create eight Composers using the composerNotes lists
            val composers = composerNotes.map { notes ->
                Composer(tune,notes)
            }

            // Create eight Threads, one per Composer
            val threads = composers.map { composer ->
                Thread(composer)
            }

            // Start the threads
            threads.forEach(Thread::start)

            // Join the threads
            threads.forEach(Thread::join)

            assertEquals(expectedNotes, tune.notes.toSet())
        }
    }


}
