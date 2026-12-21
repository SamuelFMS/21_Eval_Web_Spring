package fr.fms.distopia.services;

import fr.fms.distopia.dao.CityRepository;
import fr.fms.distopia.dto.CitySearch;
import fr.fms.distopia.entities.City;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class CityService {
    private final CityRepository cityRepository;

    public List<City> findAll() {
        return cityRepository.findAll();
    }

    public Page<City> findAll(CitySearch citySearch) {
        return cityRepository.findByNameContains(citySearch.getKeyword(), PageRequest.of(citySearch.getPage(), citySearch.getPageSize(), Sort.by("id")));
    }

    public City findById(long id) {
        return cityRepository.findById(id).orElse(null);
    }

    public void saveCity(City city) {
        cityRepository.save(city);
    }

    public boolean deleteCity(long id) {
        try {
            cityRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
