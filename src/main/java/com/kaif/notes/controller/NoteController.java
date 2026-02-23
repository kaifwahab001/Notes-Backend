package com.kaif.notes.controller;

import com.kaif.notes.Dto.ApiResponse;
import com.kaif.notes.entity.Note;
import com.kaif.notes.service.NoteService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {

    private final NoteService noteService;

    @GetMapping
        public ResponseEntity<ApiResponse> getNotes(
            Authentication authentication,
            HttpServletRequest request) {

        List<Note> notes = noteService.getUserNotes(authentication.getName());

        return ResponseEntity.ok(buildSuccessResponse(
            HttpStatus.OK,
            "Notes fetched successfully",
            request,
            notes
        ));
        }

        @GetMapping("/archived")
        public ResponseEntity<ApiResponse> getArchivedNotes(
            Authentication authentication,
            HttpServletRequest request) {

        List<Note> notes = noteService.getArchivedNotes(authentication.getName());

        return ResponseEntity.ok(buildSuccessResponse(
            HttpStatus.OK,
            "Archived notes fetched successfully",
            request,
            notes
        ));
        }

        @GetMapping("/trashed")
        public ResponseEntity<ApiResponse> getTrashedNotes(
            Authentication authentication,
            HttpServletRequest request) {

        List<Note> notes = noteService.getTrashedNotes(authentication.getName());

        return ResponseEntity.ok(buildSuccessResponse(
            HttpStatus.OK,
            "Trashed notes fetched successfully",
            request,
            notes
        ));
        }

        @GetMapping("/search")
        public ResponseEntity<ApiResponse> searchNotes(
            @RequestParam String keyword,
            Authentication authentication,
            HttpServletRequest request) {

        List<Note> notes = noteService.searchNotes(authentication.getName(), keyword);

        return ResponseEntity.ok(buildSuccessResponse(
            HttpStatus.OK,
            "Search completed successfully",
            request,
            notes
        ));
    }

    @PostMapping
        public ResponseEntity<ApiResponse> createNote(
            @RequestBody Note note,
            Authentication authentication,
            HttpServletRequest request) {

        Note saved = noteService.createNote(note, authentication.getName());

        return new ResponseEntity<>(
            buildSuccessResponse(
                HttpStatus.CREATED,
                "Note created successfully",
                request,
                saved
            ),
            HttpStatus.CREATED
        );
        }

        @PutMapping("/{id}")
        public ResponseEntity<ApiResponse> updateNote(
            @PathVariable Long id,
            @RequestBody Note note,
            Authentication authentication,
            HttpServletRequest request) {

        Note updated = noteService.updateNote(id, note, authentication.getName());

        return ResponseEntity.ok(buildSuccessResponse(
            HttpStatus.OK,
            "Note updated successfully",
            request,
            updated
        ));
        }

        @PatchMapping("/{id}/pin")
        public ResponseEntity<ApiResponse> togglePin(
            @PathVariable Long id,
            Authentication authentication,
            HttpServletRequest request) {

        Note updated = noteService.togglePin(id, authentication.getName());

        return ResponseEntity.ok(buildSuccessResponse(
            HttpStatus.OK,
            "Note pin status updated successfully",
            request,
            updated
        ));
        }

        @PatchMapping("/{id}/archive")
        public ResponseEntity<ApiResponse> toggleArchive(
            @PathVariable Long id,
            Authentication authentication,
            HttpServletRequest request) {

        Note updated = noteService.toggleArchive(id, authentication.getName());

        return ResponseEntity.ok(buildSuccessResponse(
            HttpStatus.OK,
            "Note archive status updated successfully",
            request,
            updated
        ));
        }

        @PatchMapping("/{id}/trash")
        public ResponseEntity<ApiResponse> moveToTrash(
            @PathVariable Long id,
            Authentication authentication,
            HttpServletRequest request) {

        Note updated = noteService.moveToTrash(id, authentication.getName());

        return ResponseEntity.ok(buildSuccessResponse(
            HttpStatus.OK,
            "Note moved to trash successfully",
            request,
            updated
        ));
        }

        @PatchMapping("/{id}/restore")
        public ResponseEntity<ApiResponse> restoreNote(
            @PathVariable Long id,
            Authentication authentication,
            HttpServletRequest request) {

        Note updated = noteService.restoreFromTrash(id, authentication.getName());

        return ResponseEntity.ok(buildSuccessResponse(
            HttpStatus.OK,
            "Note restored successfully",
            request,
            updated
        ));
    }

    @DeleteMapping("/{id}")
        public ResponseEntity<ApiResponse> deleteNote(
            @PathVariable Long id,
            Authentication authentication,
            HttpServletRequest request) {

        noteService.deleteNote(id, authentication.getName());

        return ResponseEntity.ok(buildSuccessResponse(
            HttpStatus.OK,
            "Note deleted successfully",
            request,
            null
        ));
        }

        private ApiResponse buildSuccessResponse(
            HttpStatus status,
            String message,
            HttpServletRequest request,
            Object data) {

        return ApiResponse.builder()
            .status(status.value())
            .error(null)
            .message(message)
            .path(request.getRequestURI())
            .data(data)
            .timestamp(LocalDateTime.now())
            .build();
    }
}
