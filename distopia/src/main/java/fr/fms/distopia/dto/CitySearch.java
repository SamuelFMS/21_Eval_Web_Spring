package fr.fms.distopia.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CitySearch {
    private String keyword="";
    private int page = 0;
    private int pageSize = 5;
}
