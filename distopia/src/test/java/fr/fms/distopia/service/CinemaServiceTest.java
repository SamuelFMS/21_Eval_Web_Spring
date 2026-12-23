package fr.fms.distopia.service;

import fr.fms.distopia.dao.CinemaRepository;
import fr.fms.distopia.entities.Cinema;
import fr.fms.distopia.services.CinemaService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CinemaServiceTest {
    @Mock
    private CinemaRepository cinemaRepository;

    @InjectMocks
    private CinemaService cinemaService;

    @Test
    void shouldFindAll() {
        // Given
        Cinema cinema = new Cinema();
        when(cinemaRepository.findByDeleted(false)).thenReturn(List.of(cinema));
        // When
        List<Cinema> results = cinemaService.findAll();
        // Then
        assertThat(results).hasSize(1);
    }
}