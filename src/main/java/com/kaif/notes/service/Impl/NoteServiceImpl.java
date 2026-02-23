package com.kaif.notes.service.Impl;

import com.kaif.notes.core.errors.exceptions.BadResquestException;
import com.kaif.notes.core.errors.exceptions.ResourceNotFoundException;
import com.kaif.notes.entity.Note;
import com.kaif.notes.entity.User;
import com.kaif.notes.repository.NoteRepository;
import com.kaif.notes.repository.UserRepository;
import com.kaif.notes.service.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NoteServiceImpl implements NoteService {
    private final NoteRepository noteRepository;
    private final UserRepository userRepository;

    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    private Note getNoteByIdAndUser(Long id, Long userId) {
        return noteRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Note not found"));
    }

    @Override
    public List<Note> getUserNotes(String email) {
        User user = getUserByEmail(email);
        return noteRepository.findByUserIdAndTrashedFalseAndArchivedFalseOrderByPinnedDescUpdatedAtDesc(user.getId());
    }

    @Override
    public List<Note> getArchivedNotes(String email) {
        User user = getUserByEmail(email);
        return noteRepository.findByUserIdAndArchivedTrueAndTrashedFalseOrderByPinnedDescUpdatedAtDesc(user.getId());
    }

    @Override
    public List<Note> getTrashedNotes(String email) {
        User user = getUserByEmail(email);
        return noteRepository.findByUserIdAndTrashedTrueOrderByUpdatedAtDesc(user.getId());
    }

    @Override
    public List<Note> searchNotes(String email, String keyword) {
        User user = getUserByEmail(email);

        if (keyword == null || keyword.trim().isEmpty()) {
            throw new BadResquestException("Keyword is required");
        }

        return noteRepository.searchByUserAndKeyword(user.getId(), keyword.trim());
    }

    @Override
    public Note createNote(Note note, String email) {
        User user = getUserByEmail(email);

        note.setUser(user);
        if (note.getColor() == null || note.getColor().isBlank()) {
            note.setColor("#ffffff");
        }
        note.setCreatedAt(LocalDateTime.now());
        note.setUpdatedAt(LocalDateTime.now());

        return noteRepository.save(note);
    }

    @Override
    public Note updateNote(Long id, Note updatedNote, String email) {
        User user = getUserByEmail(email);
        Note note = getNoteByIdAndUser(id, user.getId());

        note.setTitle(updatedNote.getTitle());
        note.setContent(updatedNote.getContent());
        note.setColor(updatedNote.getColor());
        note.setPinned(updatedNote.isPinned());
        note.setArchived(updatedNote.isArchived());
        note.setTrashed(updatedNote.isTrashed());
        note.setUpdatedAt(LocalDateTime.now());

        return noteRepository.save(note);
    }

    @Override
    public Note togglePin(Long id, String email) {
        User user = getUserByEmail(email);
        Note note = getNoteByIdAndUser(id, user.getId());

        note.setPinned(!note.isPinned());
        note.setUpdatedAt(LocalDateTime.now());

        return noteRepository.save(note);
    }

    @Override
    public Note toggleArchive(Long id, String email) {
        User user = getUserByEmail(email);
        Note note = getNoteByIdAndUser(id, user.getId());

        note.setArchived(!note.isArchived());
        note.setUpdatedAt(LocalDateTime.now());

        return noteRepository.save(note);
    }

    @Override
    public Note moveToTrash(Long id, String email) {
        User user = getUserByEmail(email);
        Note note = getNoteByIdAndUser(id, user.getId());

        note.setTrashed(true);
        note.setArchived(false);
        note.setPinned(false);
        note.setUpdatedAt(LocalDateTime.now());

        return noteRepository.save(note);
    }

    @Override
    public Note restoreFromTrash(Long id, String email) {
        User user = getUserByEmail(email);
        Note note = getNoteByIdAndUser(id, user.getId());

        if (!note.isTrashed()) {
            throw new BadResquestException("Note is not in trash");
        }

        note.setTrashed(false);
        note.setUpdatedAt(LocalDateTime.now());

        return noteRepository.save(note);
    }

    @Override
    public void deleteNote(Long id, String email) {
        User user = getUserByEmail(email);
        Note note = getNoteByIdAndUser(id, user.getId());

        noteRepository.delete(note);
    }
}
