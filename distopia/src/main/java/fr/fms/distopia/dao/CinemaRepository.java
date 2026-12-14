package fr.fms.distopia.dao;

import fr.fms.distopia.entities.Cinema;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CinemaRepository extends JpaRepository<Cinema, Long> {
    /*
        private int page = 0;
    private int pageSize = 5;
    private String keyword = "";
    private String city = "";
     */
    Page<Cinema> findByNameContainsAndCity_Name(String name, String city, Pageable pageable);

    Page<Cinema> findByNameContains(String name, Pageable pageable);
}
