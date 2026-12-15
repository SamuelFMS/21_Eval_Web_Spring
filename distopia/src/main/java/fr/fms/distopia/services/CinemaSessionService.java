package fr.fms.distopia.services;

import fr.fms.distopia.dao.CinemaSessionRepository;
import fr.fms.distopia.entities.CinemaSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CinemaSessionService {
    private final CinemaSessionRepository cinemaSessionRepository;


    public CinemaSession findById(Long id) {
        return cinemaSessionRepository.findById(id).orElse(null);
    }

    public void saveCinemaSession(CinemaSession cinemaSession) {
        cinemaSessionRepository.save(cinemaSession);
    }
}
