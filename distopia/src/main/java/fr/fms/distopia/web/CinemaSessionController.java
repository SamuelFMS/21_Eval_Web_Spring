package fr.fms.distopia.web;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class CinemaSessionController {
    @GetMapping("/cinema-session-form")
    public String cinemaSessionForm(Model model) {
        return "cinema-session-form";
    }
}
