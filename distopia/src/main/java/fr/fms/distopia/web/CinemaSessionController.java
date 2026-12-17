package fr.fms.distopia.web;

import fr.fms.distopia.dto.CinemaSessionSearch;
import fr.fms.distopia.entities.Cinema;
import fr.fms.distopia.entities.CinemaSession;
import fr.fms.distopia.services.CinemaService;
import fr.fms.distopia.services.CinemaSessionService;
import fr.fms.distopia.services.MovieService;
import fr.fms.distopia.services.ReservateService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
@RequiredArgsConstructor
public class CinemaSessionController {
    private final CinemaSessionService cinemaSessionService;
    private final CinemaService cinemaService;
    private final MovieService movieService;
    private final ReservateService reservateService;

    @GetMapping("/cinema-session-form")
    public String cinemaSessionForm(Model model, @RequestParam(required = false) Long id, HttpSession session) {
        if(session.getAttribute("clientRole").equals("ROLE_ADMIN")) {
            CinemaSession cinemaSession = id == null ? new CinemaSession() : cinemaSessionService.findById(id);
            model.addAttribute("cinemaSession", cinemaSession);
            model.addAttribute("cinemas", cinemaService.findAll());
            model.addAttribute("movies", movieService.findAll());
            return "cinema-session-form";
        }else {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
    }

    @PostMapping("/cinema-session-save")
    public String saveCinemaSession(Model model, @ModelAttribute @Valid CinemaSession cinemaSession, BindingResult bindingResult, HttpSession session) {
        if(session.getAttribute("clientRole").equals("ROLE_ADMIN")) {
            if(bindingResult.hasErrors()) {
                model.addAttribute("cinemas", cinemaService.findAll());
                model.addAttribute("movies", movieService.findAll());
                return "cinema-session-form";
            }
            cinemaSessionService.saveCinemaSession(cinemaSession);
            return "redirect:/cinema-session";
        } else {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
    }

    @GetMapping("/cinema-session")
    public String cinemaSession(Model model,
                                @ModelAttribute CinemaSessionSearch cinemaSessionSearch) {
        model.addAttribute("cinemaSessions", cinemaSessionService.getCinemaSessions(cinemaSessionSearch));
        model.addAttribute("cinemaSessionsSearch", cinemaSessionSearch);
        model.addAttribute("cinemas", cinemaService.findAll());
        model.addAttribute("movies", movieService.findAll());
        return  "cinema-session";
    }

    @PostMapping("/cinema-session-reservation")
    public String reservateCinemaSession(RedirectAttributes redirectAttributes, @ModelAttribute CinemaSessionSearch cinemaSessionSearch, @RequestParam Long cinemaSessionId, HttpSession session) {
        CinemaSession cinemaSession = cinemaSessionService.findById(cinemaSessionId);
        reservateService.reservate(cinemaSession, session);
        redirectAttributes.addFlashAttribute("cinemaSessionSearch", cinemaSessionSearch);
        return "redirect:/cinema-session";
    }

    @PostMapping("delete-cinema-session")
    public String deleteCinema(@RequestParam Long cinemaSessionId, HttpSession session) {
        if(session.getAttribute("clientRole").equals("ROLE_ADMIN")) {
            CinemaSession cinemaSession = cinemaSessionService.findById(cinemaSessionId);
            cinemaSessionService.deleteCinemaSession(cinemaSession);
            return "redirect:/cinema-session";
        } else {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
    }
}
