package fr.fms.distopia.dao;

import fr.fms.distopia.entities.City;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CityRepository extends JpaRepository<City, Long> {
}
