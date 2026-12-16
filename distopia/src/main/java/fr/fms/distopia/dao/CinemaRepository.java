package fr.fms.distopia.dao;

import fr.fms.distopia.entities.Cinema;
import fr.fms.distopia.entities.CinemaSession;
import fr.fms.distopia.entities.City;
import fr.fms.distopia.entities.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CinemaRepository extends JpaRepository<Cinema, Long> {
    /*
        private int page = 0;
    private int pageSize = 5;
    private String keyword = "";
    private String city = "";
     */
    @Query("SELECT c FROM Cinema c WHERE (c.name LIKE %:cinemaName%) AND (:city IS NULL OR c.city = :city) AND (c.deleted=false)")
    Page<Cinema> findCinemas(@Param("cinemaName") String cinemaName, @Param("city") City city, Pageable pageable);

    Page<Cinema> findByNameContainsAndCity_Name(String name, String city, Pageable pageable);

    Page<Cinema> findByNameContains(String name, Pageable pageable);

    List<Cinema> findByDeleted(boolean deleted);
}
