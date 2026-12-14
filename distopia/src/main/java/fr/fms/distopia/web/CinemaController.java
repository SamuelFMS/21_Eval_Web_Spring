package fr.fms.distopia.web;

import fr.fms.distopia.dto.CinemaSearch;
import fr.fms.distopia.services.CinemaService;
import fr.fms.distopia.services.CityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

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
}
