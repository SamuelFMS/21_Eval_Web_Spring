package fr.fms.distopia.services;

import fr.fms.distopia.dao.MovieRepository;
import fr.fms.distopia.dto.MovieSearch;
import fr.fms.distopia.entities.Cinema;
import fr.fms.distopia.entities.Movie;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;
    public Page<Movie> getMovies(MovieSearch movieSearch) {
        return movieRepository.findMovie(movieSearch.getCinema(), movieSearch.getKeyword(), PageRequest.of(movieSearch.getPage(), movieSearch.getPageSize(), Sort.by("id")));
    }
    public List<Movie> findAll(){
        return movieRepository.findByDeleted(false);
    }
    public void saveMovie(Movie movie) {
        movieRepository.save(movie);
    }
    public Movie findById(Long id){
        return movieRepository.findById(id).orElse(null);
    }

    public void deleteMovie(Movie movie) {
        movie.setDeleted(true);
        movieRepository.save(movie);
    }
}
