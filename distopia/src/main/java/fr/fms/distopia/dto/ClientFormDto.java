package fr.fms.distopia.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ClientFormDto {
    @NotBlank(message = "Le nom d'utilisateur est obligatoire")
    @Size(min = 3, max = 100, message = "Le nom d'utilisateur doit contenir entre 3 et 100 caractères")
    private String user;
    @NotBlank(message = "Le mot de passe est obligatoire")
    @Size(min = 3, max = 100, message = "Le mot de passe doit contenir entre 3 et 100 caractères")
    private String password;
}
