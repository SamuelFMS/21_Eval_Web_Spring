package fr.fms.distopia.web;

import fr.fms.distopia.dto.CinemaSearch;
import fr.fms.distopia.entities.Cinema;
import fr.fms.distopia.entities.CinemaSession;
import fr.fms.distopia.services.CinemaService;
import fr.fms.distopia.services.CityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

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
    public String cinemaForm(Model model, @RequestParam(required = false) Long id) {
        Cinema cinema = id == null?new Cinema():cinemaService.findById(id);
        model.addAttribute("cinema", cinema);
        model.addAttribute("cities", cityService.findAll());
        return "cinema-form";
    }
}
