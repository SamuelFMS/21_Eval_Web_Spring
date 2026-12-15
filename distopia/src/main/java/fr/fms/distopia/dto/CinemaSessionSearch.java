package fr.fms.distopia.dto;

import fr.fms.distopia.entities.Cinema;
import fr.fms.distopia.entities.Movie;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CinemaSessionSearch {
    private int page = 0;
    private int pageSize = 5;
    private Cinema cinema = null;
    private Movie movie = null;
}
