package fr.fms.distopia.web;

import fr.fms.distopia.dto.ReservationFormDto;
import fr.fms.distopia.entities.CinemaSession;
import fr.fms.distopia.entities.Reserved;
import fr.fms.distopia.services.CinemaSessionService;
import fr.fms.distopia.services.ReservateService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class ReservationController {
    private final CinemaSessionService cinemaSessionService;
    private final ReservateService reservateService;

    @GetMapping("/reservate")
    public String reservate(@RequestParam long id, Model model, HttpSession session) {
        CinemaSession cinemaSession=cinemaSessionService.findById(id);
        model.addAttribute("cinemaSession", cinemaSession);
        ReservationFormDto reservationFormDto=new ReservationFormDto();
        reservationFormDto.setCinemaSession(cinemaSession);
        model.addAttribute("reservation", reservationFormDto);
        return "reservate";
    }

    @PostMapping("/reservation")
    public String reservation(@ModelAttribute @Valid ReservationFormDto reservationFormDto, HttpSession session, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "movie-form";
        }
        System.out.println("reservationFormDto = " + reservationFormDto);
        reservateService.reservate(reservationFormDto, session);
        return "redirect:/cinema-session";
    }
}
