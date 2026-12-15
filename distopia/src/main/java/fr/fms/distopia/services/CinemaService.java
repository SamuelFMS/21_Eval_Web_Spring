package fr.fms.distopia.services;

import fr.fms.distopia.dao.CinemaRepository;
import fr.fms.distopia.dto.CinemaSearch;
import fr.fms.distopia.entities.Cinema;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CinemaService {
    private final CinemaRepository cinemaRepository;
    public Page<Cinema> getCinemas(CinemaSearch cinemaSearch) {
        if(cinemaSearch.getCity().isBlank()) {
            return cinemaRepository.findByNameContains(cinemaSearch.getKeyword(), PageRequest.of(cinemaSearch.getPage(), cinemaSearch.getPageSize(), Sort.by("id")));
        }
        return cinemaRepository.findByNameContainsAndCity_Name(cinemaSearch.getKeyword(), cinemaSearch.getCity(), PageRequest.of(cinemaSearch.getPage(), cinemaSearch.getPageSize(), Sort.by("id")));
    }
    public List<Cinema> findAll(){
        return cinemaRepository.findAll();
    }
    public Cinema findById(long id){
        return cinemaRepository.findById(id).orElse(null);
    }

    public void saveCinema(Cinema cinema) {
        cinemaRepository.save(cinema);
    }
}
