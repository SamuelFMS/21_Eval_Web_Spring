package fr.fms.distopia.web;

import fr.fms.distopia.dto.CinemaSearch;
import fr.fms.distopia.dto.CitySearch;
import fr.fms.distopia.services.CityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
@RequiredArgsConstructor
public class CityController {
    private final CityService cityService;
    @GetMapping("/cities")
    public String villes(Model model,
                         @ModelAttribute CitySearch citySearch) {
        model.addAttribute("cinemaSearch", citySearch);
        model.addAttribute("cities", cityService.findAll(citySearch));
        return "cities";
    }

    @GetMapping("city-form")
    public String cityForm(Model model,
                            @RequestParam(required = false) Long id,
                            HttpSession session) {
        if (session.getAttribute("clientRole").equals("ROLE_ADMIN")) {
            City city = id == null ? new City() : cityService.findById(id);
            model.addAttribute("city", city);
            return "city-form";
        } else {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
    }
}
