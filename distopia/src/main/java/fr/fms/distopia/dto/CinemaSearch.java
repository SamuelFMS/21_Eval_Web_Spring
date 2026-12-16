package fr.fms.distopia.dto;

import fr.fms.distopia.entities.City;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CinemaSearch {
    private int page = 0;
    private int pageSize = 5;
    private String keyword = "";
    private City city = null;
}
