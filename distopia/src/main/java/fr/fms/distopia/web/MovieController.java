package fr.fms.distopia.web;

import fr.fms.distopia.dto.MovieSearch;
import fr.fms.distopia.services.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
@RequiredArgsConstructor
public class MovieController {
    private final MovieService movieService;
    @GetMapping("/movies")
    public String movies(Model model,
                         @ModelAttribute MovieSearch movieSearch) {
        model.addAttribute("movies", movieService.getMovies(movieSearch));
        return "movies";
    }
}
