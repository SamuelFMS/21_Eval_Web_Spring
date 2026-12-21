package fr.fms.distopia.web;

import fr.fms.distopia.dto.CitySearch;
import fr.fms.distopia.entities.Cinema;
import fr.fms.distopia.entities.City;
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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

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

    @PostMapping("/city-save")
    public String saveCinemaSession(Model model, @ModelAttribute @Valid City city, BindingResult bindingResult, HttpSession session) {
        if (session.getAttribute("clientRole").equals("ROLE_ADMIN")) {
            if (bindingResult.hasErrors()) {
                return "city-form";
            }
            cityService.saveCity(city);
            return "redirect:/cities";
        } else {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
    }

    @PostMapping("delete-city")
    public String deleteCinema(@RequestParam Long cityId, HttpSession session, RedirectAttributes redirectAttributes) {
        if (session.getAttribute("clientRole").equals("ROLE_ADMIN")) {
            if(cityService.deleteCity(cityId)){

            }else {
                redirectAttributes.addFlashAttribute("error", "cinema ne peux pas etre supprimer");
            }
            return "redirect:/cities";
        } else {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
    }
}
