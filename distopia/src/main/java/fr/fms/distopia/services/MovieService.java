package fr.fms.distopia.services;

import fr.fms.distopia.dao.MovieRepository;
import fr.fms.distopia.dto.MovieSearch;
import fr.fms.distopia.entities.Movie;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;
    public Page<Movie> getMovies(MovieSearch movieSearch) {
        return movieRepository.findByTitleContains(movieSearch.getKeyword() ,PageRequest.of(movieSearch.getPage(), movieSearch.getPageSize(), Sort.by("id")));
    }
}
