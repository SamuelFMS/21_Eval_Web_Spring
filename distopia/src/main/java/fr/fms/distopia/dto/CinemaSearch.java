package fr.fms.distopia.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CinemaSearch {
    private int page = 0;
    private int pageSize = 10;
    private String keyword = "";
    private String city = "";
}
