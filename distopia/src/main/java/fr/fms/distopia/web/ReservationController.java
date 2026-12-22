package fr.fms.distopia.web;

import fr.fms.distopia.dto.ReservationFormDto;
import fr.fms.distopia.entities.CinemaSession;
import fr.fms.distopia.entities.Reserved;
import fr.fms.distopia.services.CinemaSessionService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class ReservationController {
    private final CinemaSessionService cinemaSessionService;

    @GetMapping("/reservate")
    public String reservate(@RequestParam long id, Model model, HttpSession session) {
        CinemaSession cinemaSession=cinemaSessionService.findById(id);
        model.addAttribute("cinemaSession", cinemaSession);
        model.addAttribute("reservation", new ReservationFormDto());
        return "reservate";
    }
}
