package fr.fms.distopia.services;

import fr.fms.distopia.dao.CinemaSessionRepository;
import fr.fms.distopia.entities.CinemaSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalTime;

@Service
@RequiredArgsConstructor
public class CinemaSessionService {
    private final CinemaSessionRepository cinemaSessionRepository;


    public CinemaSession findById(Long id) {
        return cinemaSessionRepository.findById(id).orElse(null);
    }

    public void saveCinemaSession(CinemaSession cinemaSession) {
        if(cinemaSession.getEndTime() == null) {
            LocalTime duration = cinemaSession.getMovie().getDuration();
            if(duration != null && cinemaSession.getStartTime() != null) {
                cinemaSession.setEndTime(cinemaSession.getStartTime().plusHours(duration.getHour()).plusMinutes(duration.getMinute()).plusSeconds(duration.getSecond()));
            }
        }
        cinemaSessionRepository.save(cinemaSession);
    }
}
