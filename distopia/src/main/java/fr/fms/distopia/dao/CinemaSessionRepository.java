package fr.fms.distopia.dao;

import fr.fms.distopia.entities.CinemaSession;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CinemaSessionRepository extends JpaRepository<CinemaSession, Long> {
}
