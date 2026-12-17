package fr.fms.distopia.dao;

import fr.fms.distopia.entities.Cinema;
import fr.fms.distopia.entities.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    Page<Movie> findByTitleContainsAndDeletedFalse(String title, Pageable pageable);

    @Query("""
            SELECT DISTINCT m FROM Movie m
            JOIN m.cinemaSessions cs
            JOIN cs.cinema c
            WHERE m.title LIKE %:title%
            AND (:cinema IS NULL OR c = :cinema)
            AND m.deleted = false
            """)
    Page<Movie> findMovie(@Param("cinema") Cinema cinema, @Param("title") String title, Pageable pageable);

    List<Movie> findByDeleted(boolean deleted);
}
