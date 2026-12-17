package fr.fms.distopia.web;

import fr.fms.distopia.dto.MovieSearch;
import fr.fms.distopia.entities.Cinema;
import fr.fms.distopia.entities.CinemaSession;
import fr.fms.distopia.entities.Movie;
import fr.fms.distopia.services.MovieService;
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
public class MovieController {
    private final MovieService movieService;
    @GetMapping("/movies")
    public String movies(Model model,
                         @ModelAttribute MovieSearch movieSearch) {
        model.addAttribute("movies", movieService.getMovies(movieSearch));
        return "movies";
    }

    @GetMapping("movie-form")
    public String movieForm(Model model,
                            @RequestParam(required = false) Long id,
                            HttpSession session) {
        if(session.getAttribute("clientRole").equals("ROLE_ADMIN")) {
            Movie movie = id == null ? new Movie() : movieService.findById(id);
            model.addAttribute("movie", movie);
            return "movie-form";
        } else {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
    }

    @PostMapping("movie-save")
    public String movieSave(Model model, @ModelAttribute @Valid Movie movie, BindingResult bindingResult,
                            HttpSession session) {
        if(session.getAttribute("clientRole").equals("ROLE_ADMIN")) {
            if (bindingResult.hasErrors()) {
                return "movie-form";
            }
            movieService.saveMovie(movie);
            return "redirect:/movies";
        } else {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
    }

    @PostMapping("delete-movie")
    public String deleteCinema(@RequestParam Long movieId, HttpSession session){
        if(session.getAttribute("clientRole").equals("ROLE_ADMIN")) {
            Movie movie = movieService.findById(movieId);
            movieService.deleteMovie(movie);
            return "redirect:/movies";
        } else {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
    }
}
