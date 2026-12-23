package fr.fms.distopia.services;

import fr.fms.distopia.dao.ReservedRepository;
import fr.fms.distopia.dto.ReservationFormDto;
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

    public void reservate(ReservationFormDto reservationFormDto, HttpSession httpSession) {
        Object username = httpSession.getAttribute("clientUsername");
        Client client = null;
        if (username != null) {
            client = clientService.findByUser(username.toString());
        }
        Reserved reservation = new Reserved(null, reservationFormDto.getEmail(), reservationFormDto.getTarif(), reservationFormDto.getCinemaSession(), client);
        reservedRepository.save(reservation);
    }
}
