package fr.fms.distopia.services;

import fr.fms.distopia.dao.CinemaRepository;
import fr.fms.distopia.dao.ReservedRepository;
import fr.fms.distopia.entities.CinemaSession;
import fr.fms.distopia.entities.Reserved;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReservateService {
    private final ReservedRepository reservedRepository;
    public void reservate(CinemaSession cinemaSession) {
        Reserved reserved = new Reserved(null, cinemaSession);
        reservedRepository.save(reserved);
    }
}
