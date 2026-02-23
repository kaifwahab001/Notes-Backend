package com.kaif.notes.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.kaif.notes.entity.Note;

public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByUserId(Long userId);

    List<Note> findByUserIdAndTrashedFalseAndArchivedFalseOrderByPinnedDescUpdatedAtDesc(Long userId);

    List<Note> findByUserIdAndArchivedTrueAndTrashedFalseOrderByPinnedDescUpdatedAtDesc(Long userId);

    List<Note> findByUserIdAndTrashedTrueOrderByUpdatedAtDesc(Long userId);

    Optional<Note> findByIdAndUserId(Long id, Long userId);

    @Query("""
            SELECT n FROM Note n
            WHERE n.user.id = :userId
              AND n.trashed = false
              AND (LOWER(n.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
                   OR LOWER(n.content) LIKE LOWER(CONCAT('%', :keyword, '%')))
            ORDER BY n.pinned DESC, n.updatedAt DESC
            """)
    List<Note> searchByUserAndKeyword(@Param("userId") Long userId, @Param("keyword") String keyword);
}
