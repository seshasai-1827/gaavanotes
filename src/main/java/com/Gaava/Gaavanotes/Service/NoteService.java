package com.Gaava.Gaavanotes.Service;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Gaava.Gaavanotes.Dao.Note;
import com.Gaava.Gaavanotes.Dao.NoteRepository;


@Service
public class NoteService {

    @Autowired
    private NoteRepository noteRepository;

    public String fetchURL(String url) {
        Optional<Note> existingNote = noteRepository.findById(url);
        if (!existingNote.isPresent()) {
            noteRepository.insert(new Note(url,""));
        }
        return url;
    }

    public String getNoteByUrl(String url) {
        Optional<Note> note = noteRepository.findById(url);
        if (note.isPresent()) {
            return note.get().getText();
        }
        return "Note not found";
    }

    public String updateNote(String url , String text){
        Optional<Note> note = noteRepository.findById(url);
        if (note.isPresent()) {
            Note updatedNote = note.get();
            updatedNote.setText(text);
            noteRepository.save(updatedNote);
            return "saved successfully";
        }
        return "Note not found";
    }
}
