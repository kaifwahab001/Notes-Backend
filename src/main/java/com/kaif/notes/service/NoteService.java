package com.kaif.notes.service;

import com.kaif.notes.entity.Note;

import java.util.List;

public interface NoteService {

    List<Note> getUserNotes(String email);

    List<Note> getArchivedNotes(String email);

    List<Note> getTrashedNotes(String email);

    List<Note> searchNotes(String email, String keyword);

    Note createNote(Note note, String email);

    Note updateNote(Long id, Note note, String email);

    Note togglePin(Long id, String email);

    Note toggleArchive(Long id, String email);

    Note moveToTrash(Long id, String email);

    Note restoreFromTrash(Long id, String email);

    void deleteNote(Long id, String email);
}
