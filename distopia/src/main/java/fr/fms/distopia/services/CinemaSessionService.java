package fr.fms.distopia.services;

import fr.fms.distopia.dao.CinemaSessionRepository;
import fr.fms.distopia.dto.CinemaSessionSearch;
import fr.fms.distopia.entities.CinemaSession;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalTime;

@Service
@RequiredArgsConstructor
public class CinemaSessionService {
    private final CinemaSessionRepository cinemaSessionRepository;


    public Page<CinemaSession> getCinemaSessions(CinemaSessionSearch cinemaSessionSearch) {
        return cinemaSessionRepository.findCinemaSession(cinemaSessionSearch.getCinema(), cinemaSessionSearch.getMovie(), PageRequest.of(cinemaSessionSearch.getPage(), cinemaSessionSearch.getPageSize(), Sort.by("id")));
    }

    public CinemaSession findById(Long id) {
        return cinemaSessionRepository.findById(id).orElse(null);
    }

    public void saveCinemaSession(CinemaSession cinemaSession) {
        if (cinemaSession.getEndTime() == null) {
            LocalTime duration = cinemaSession.getMovie().getDuration();
            if (duration != null && cinemaSession.getStartTime() != null) {
                cinemaSession.setEndTime(cinemaSession.getStartTime().plusHours(duration.getHour()).plusMinutes(duration.getMinute()).plusSeconds(duration.getSecond()));
            }
        }
        cinemaSessionRepository.save(cinemaSession);
    }

    public void deleteCinemaSession(CinemaSession cinemaSession) {
        cinemaSession.setDeleted(true);
        cinemaSessionRepository.save(cinemaSession);
    }
}
