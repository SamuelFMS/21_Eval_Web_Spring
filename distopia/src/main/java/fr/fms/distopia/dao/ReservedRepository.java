package fr.fms.distopia.dao;

import fr.fms.distopia.entities.Reserved;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservedRepository extends JpaRepository<Reserved, Long> {
}
