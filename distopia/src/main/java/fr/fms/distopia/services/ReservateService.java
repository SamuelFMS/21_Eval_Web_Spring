package fr.fms.distopia.services;

import fr.fms.distopia.dao.CinemaRepository;
import fr.fms.distopia.dao.ReservedRepository;
import fr.fms.distopia.entities.CinemaSession;
import fr.fms.distopia.entities.Client;
import fr.fms.distopia.entities.Reserved;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReservateService {
    private final ReservedRepository reservedRepository;
    private final ClientService clientService;
    public void reservate(CinemaSession cinemaSession, HttpSession httpSession) {
        Object username = httpSession.getAttribute("clientUsername");
        if(username != null) {
            Client clientReservation = clientService.findByUser(username.toString());
            Reserved reserved = new Reserved(null, cinemaSession, clientReservation);
            reservedRepository.save(reserved);
        } else {
            Reserved reserved = new Reserved(null, cinemaSession, null);
            reservedRepository.save(reserved);
        }
    }
}
