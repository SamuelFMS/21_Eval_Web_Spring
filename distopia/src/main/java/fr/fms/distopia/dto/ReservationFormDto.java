package fr.fms.distopia.dto;

import fr.fms.distopia.entities.CinemaSession;
import lombok.Data;

@Data
public class ReservationFormDto {
    String email;
    String prenom;
    String nom;
    String tarif;
    CinemaSession cinemaSession;
}
