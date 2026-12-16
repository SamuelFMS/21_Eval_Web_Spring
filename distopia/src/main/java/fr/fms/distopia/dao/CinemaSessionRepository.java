package fr.fms.distopia.dao;

import fr.fms.distopia.entities.Cinema;
import fr.fms.distopia.entities.CinemaSession;
import fr.fms.distopia.entities.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CinemaSessionRepository extends JpaRepository<CinemaSession, Long> {
    @Query("SELECT cs FROM CinemaSession cs WHERE (:cinema IS NULL OR cs.cinema = :cinema) AND (:movie IS NULL OR cs.movie = :movie) AND (cs.cinema.deleted=false) AND (cs.movie.deleted=false) AND (cs.deleted=false)")
    Page<CinemaSession> findCinemaSession(@Param("cinema") Cinema cinema, @Param("movie") Movie movie, Pageable pageable);
}
