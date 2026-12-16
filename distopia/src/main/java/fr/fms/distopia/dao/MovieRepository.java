package fr.fms.distopia.dao;

import fr.fms.distopia.entities.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    Page<Movie> findByTitleContainsAndDeletedFalse(String title, Pageable pageable);
}
