package fr.fms.distopia.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.Collection;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CinemaSession {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    @Positive(message = "Le nombre de places doit être supérieur à 0")
    private int maxSeats;
    @ManyToOne
    @NotNull
    private Cinema cinema;
    @ManyToOne
    @NotNull
    private Movie movie;
    @OneToMany(mappedBy = "cinemaSession")
    @ToString.Exclude
    private Collection<Reserved> reserveds;
    private boolean deleted = false;

    public int getNumberOfSeats() {
        return reserveds.size();
    }
}
