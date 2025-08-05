package tunes;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class StretchedTune implements Tune {

    Tune targettune;
    Double stretchFactor;


    public StretchedTune(Tune tune, Double stretchFactor){
        this.targettune = tune;
        this.stretchFactor = stretchFactor;
    }


    @NotNull
    @Override
    public List<Note> getNotes() {
        List<Note> notes = new ArrayList<>();
        for (Note note: targettune.getNotes()){
            Double stretchedDuration = note.getDuration() * stretchFactor;
            if (stretchedDuration > 64.0){
                stretchedDuration = 64.0;
            }
            notes.add(new Note(note.getPitch(), stretchedDuration));
        }
        return notes;
    }

    @Override
    public double getTotalDuration() {
        double totalDuration = 0.0;
        for (Note note: targettune.getNotes()){
            double stretchedDuration = note.getDuration() * stretchFactor;
            if (stretchedDuration > 64.0){
                stretchedDuration = 64.0;
            }
            totalDuration += stretchedDuration;
        }
        return totalDuration;
    }

    @Override
    public void addNote(@NotNull Note note) {
        double stretchedDuration = note.getDuration() / stretchFactor;
        if (stretchedDuration > 64.0){
            stretchedDuration = 64.0;
        }
        Note scaledNote = new Note(note.getPitch(), stretchedDuration);
        targettune.addNote(scaledNote);

    }

    @NotNull
    @Override
    public Iterator<Note> iterator() {
        return null;
    }
}