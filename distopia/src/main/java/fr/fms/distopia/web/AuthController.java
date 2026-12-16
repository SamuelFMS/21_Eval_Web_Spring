package fr.fms.distopia.web;

import fr.fms.distopia.dto.ClientFormDto;
import fr.fms.distopia.entities.Client;
import fr.fms.distopia.services.ClientService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class AuthController {
    private final ClientService clientService;

    @GetMapping("/login")
    public String authentification(Model model, HttpSession session) {
        model.addAttribute("client", new ClientFormDto());
        return "login";
    }

    @PostMapping("/login")
    public String trylogin(@ModelAttribute("client") @Valid ClientFormDto client,
                           BindingResult bindingResult,
                           HttpSession httpSession) {
        if(bindingResult.hasErrors()){
            return "login";
        }
        if(!clientService.verifyLogin(client.getUser(), client.getPassword(), httpSession)) {
            bindingResult.addError(new ObjectError("userDto", "Le mot de passe ou le login est incorrecte"));
            return "login";
        }
        return "redirect:/";
    }

    @GetMapping("/register")
    public String register(Model model, HttpSession session) {
        model.addAttribute("client", new ClientFormDto());
        return "register";
    }
    @PostMapping("/register")
    public String createAccount(@ModelAttribute("client") @Valid ClientFormDto client, BindingResult bindingResult) {
        if(bindingResult.hasErrors()){
            return "register";
        }
        clientService.tryCreateUser(client.getUser(), client.getPassword());
        return "redirect:/";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        clientService.logout(session);
        return "redirect:/";
    }
}
