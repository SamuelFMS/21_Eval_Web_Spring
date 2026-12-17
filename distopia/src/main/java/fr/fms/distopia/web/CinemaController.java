package fr.fms.distopia.web;

import fr.fms.distopia.dto.CinemaSearch;
import fr.fms.distopia.entities.Cinema;
import fr.fms.distopia.entities.CinemaSession;
import fr.fms.distopia.services.CinemaService;
import fr.fms.distopia.services.CityService;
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

@Controller
@RequiredArgsConstructor
public class CinemaController {
    private final CinemaService cinemaService;
    private final CityService cityService;

    @GetMapping("/")
    public String cinema(Model model,
                         @ModelAttribute CinemaSearch cinemaSearch) {
        model.addAttribute("cinemaSearch", cinemaSearch);
        model.addAttribute("cinemas", cinemaService.getCinemas(cinemaSearch));
        model.addAttribute("cities", cityService.findAll());
        return "cinemas";
    }

    @GetMapping("/cinema-form")
    public String cinemaForm(Model model, @RequestParam(required = false) Long id, HttpSession session) {
        if(session.getAttribute("clientRole").equals("ROLE_ADMIN")) {
            Cinema cinema = id == null ? new Cinema() : cinemaService.findById(id);
            model.addAttribute("cinema", cinema);
            model.addAttribute("cities", cityService.findAll());
            return "cinema-form";
        } else {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }

    }

    @PostMapping("/cinema-save")
    public String saveCinemaSession(Model model, @ModelAttribute @Valid Cinema cinema, BindingResult bindingResult, HttpSession session) {
        if(session.getAttribute("clientRole").equals("ROLE_ADMIN")) {
            if(bindingResult.hasErrors()) {
                model.addAttribute("cities", cityService.findAll());
                return "cinema-form";
            }
            cinemaService.saveCinema(cinema);
            return "redirect:/";
        } else {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
    }

    @PostMapping("delete-cinema")
    public String deleteCinema(@RequestParam Long cinemaId, HttpSession session) {
        if(session.getAttribute("clientRole").equals("ROLE_ADMIN")) {
            Cinema cinema = cinemaService.findById(cinemaId);
            cinemaService.deleteCinema(cinema);
            return "redirect:/";
        } else {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
    }
}
