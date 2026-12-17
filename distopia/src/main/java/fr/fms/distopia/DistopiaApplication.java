package fr.fms.distopia;

import fr.fms.distopia.dao.CinemaRepository;
import fr.fms.distopia.dao.CinemaSessionRepository;
import fr.fms.distopia.dao.CityRepository;
import fr.fms.distopia.dao.MovieRepository;
import fr.fms.distopia.dao.RoleRepository;
import fr.fms.distopia.entities.Cinema;
import fr.fms.distopia.entities.CinemaSession;
import fr.fms.distopia.entities.City;
import fr.fms.distopia.entities.Movie;
import fr.fms.distopia.entities.Role;
import fr.fms.distopia.services.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@SpringBootApplication
@RequiredArgsConstructor
public class DistopiaApplication implements CommandLineRunner {
    private final CityRepository cityRepository;
    private final CinemaRepository cinemaRepository;
    private final MovieRepository movieRepository;
    private final CinemaSessionRepository cinemaSessionRepository;
    private final RoleRepository roleRepository;
    private final ClientService clientService;

    public static void main(String[] args) {
        SpringApplication.run(DistopiaApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        City Anglet = new City(null, "Anglet", null);
        City Bayonne = new City(null, "Bayonne", null);
        City Paris = new City(null, "Paris", null);
        City Bordeaux = new City(null, "Bordeaux", null);
        City Tarnos = new City(null, "Dax", null);
        City Dax = new City(null, "Tarnos", null);
        cityRepository.save(Anglet);
        cityRepository.save(Bayonne);
        cityRepository.save(Paris);
        cityRepository.save(Bordeaux);
        cityRepository.save(Tarnos);
        cityRepository.save(Dax);

        Cinema cinemaMonCineAnglet = new Cinema(null, "MonCiné", Anglet, null, false);
        Cinema cinemaMonCineBayonne = new Cinema(null, "MonCiné", Bayonne, null, false);
        Cinema cinemaCGRBayonne = new Cinema(null, "CGR", Bayonne, null, false);
        Cinema cinemaMonCineParis = new Cinema(null, "MonCiné", Paris, null, false);
        Cinema cinemaMonCineBordeaux = new Cinema(null, "MonCiné", Bordeaux, null, false);
        Cinema cinemaMonCineTarnos = new Cinema(null, "MonCiné", Tarnos, null, false);
        Cinema cinemaMonCineDax = new Cinema(null, "MonCiné", Dax, null, false);
        Cinema cinemaLeVoxParis = new Cinema(null, "Le Vox", Paris, null, false);
        Cinema cinemaLeRexParis = new Cinema(null, "Le Rex", Paris, null, false);
        Cinema cinemaLeLuxeParis = new Cinema(null, "Le Luxe", Paris, null, false);
        Cinema cinemaLePaxParis = new Cinema(null, "Le Pax", Paris, null, false);

        cinemaRepository.save(cinemaMonCineAnglet);
        cinemaRepository.save(cinemaMonCineBayonne);
        cinemaRepository.save(cinemaCGRBayonne);
        cinemaRepository.save(cinemaMonCineParis);
        cinemaRepository.save(cinemaMonCineBordeaux);
        cinemaRepository.save(cinemaMonCineTarnos);
        cinemaRepository.save(cinemaMonCineDax);
        cinemaRepository.save(cinemaLeVoxParis);
        cinemaRepository.save(cinemaLeRexParis);
        cinemaRepository.save(cinemaLeLuxeParis);
        cinemaRepository.save(cinemaLePaxParis);

        Movie lesEvades = new Movie(null, "Les Évadés", LocalTime.of(2, 0), null, false);
        Movie leParrain = new Movie(null, "Le Parrain", LocalTime.of(3, 0), null, false);
        Movie laListeDeSchindler = new Movie(null, "La Liste de Schindler", LocalTime.of(1, 50), null, false);
        Movie forrestGump = new Movie(null, "Forrest Gump", LocalTime.of(2, 30), null, false);
        Movie newSpiderMan = new Movie(null, "New Spider Man", LocalTime.of(2, 20), null, false);
        Movie interstellar = new Movie(null, "Interstellar", LocalTime.of(3, 0), null, false);
        movieRepository.save(lesEvades);
        movieRepository.save(leParrain);
        movieRepository.save(laListeDeSchindler);
        movieRepository.save(forrestGump);
        movieRepository.save(newSpiderMan);
        movieRepository.save(interstellar);

        LocalDate today = LocalDate.now();

        cinemaSessionRepository.saveAll(List.of(
                new CinemaSession(null, today.atTime(10, 0), today.atTime(13, 0), 50, cinemaMonCineAnglet, lesEvades, null, false),
                new CinemaSession(null, today.atTime(10, 0), today.atTime(14, 0), 50, cinemaMonCineAnglet, forrestGump, null, false),
                new CinemaSession(null, today.atTime(16, 0), today.atTime(15, 0), 50, cinemaMonCineAnglet, lesEvades, null, false),
                new CinemaSession(null, today.atTime(15, 0), today.atTime(18, 0), 80, cinemaMonCineAnglet, interstellar, null, false),
                new CinemaSession(null, today.atTime(20, 0), today.atTime(22, 20), 100, cinemaCGRBayonne, newSpiderMan, null, false),
                new CinemaSession(null, today.atTime(10, 0), today.atTime(12, 0), 50, cinemaMonCineAnglet, lesEvades, null, false),
                new CinemaSession(null, today.atTime(10, 0), today.atTime(12, 0), 50, cinemaMonCineAnglet, forrestGump, null, false),
                new CinemaSession(null, today.atTime(10, 0), today.atTime(12, 0), 50, cinemaMonCineAnglet, lesEvades, null, false),
                new CinemaSession(null, today.atTime(14, 0), today.atTime(17, 0), 80, cinemaMonCineAnglet, interstellar, null, false),
                new CinemaSession(null, today.atTime(18, 0), today.atTime(20, 20), 100, cinemaCGRBayonne, newSpiderMan, null, false),
                new CinemaSession(null, today.atTime(21, 0), today.plusDays(1).atTime(0, 0), 120, cinemaCGRBayonne, leParrain, null, false),
                new CinemaSession(null, today.atTime(15, 0), today.atTime(17, 30), 60, cinemaMonCineBayonne, forrestGump, null, false),
                new CinemaSession(null, today.atTime(19, 0), today.atTime(20, 50), 40, cinemaMonCineBayonne, laListeDeSchindler, null, false),
                new CinemaSession(null, today.atTime(14, 0), today.atTime(16, 20), 150, cinemaMonCineParis, newSpiderMan, null, false),
                new CinemaSession(null, today.atTime(18, 0), today.atTime(21, 0), 200, cinemaLeRexParis, interstellar, null, false),
                new CinemaSession(null, today.atTime(20, 0), today.atTime(23, 0), 100, cinemaLeVoxParis, leParrain, null, false),
                new CinemaSession(null, today.atTime(16, 0), today.atTime(18, 0), 75, cinemaLeLuxeParis, lesEvades, null, false),
                new CinemaSession(null, today.atTime(17, 0), today.atTime(19, 30), 90, cinemaLePaxParis, forrestGump, null, false),
                new CinemaSession(null, today.plusDays(1).atTime(14, 0), today.plusDays(1).atTime(17, 0), 120, cinemaMonCineBordeaux, interstellar, null, false),
                new CinemaSession(null, today.plusDays(1).atTime(18, 0), today.plusDays(1).atTime(20, 20), 80, cinemaMonCineBordeaux, newSpiderMan, null, false),
                new CinemaSession(null, today.plusDays(1).atTime(15, 0), today.plusDays(1).atTime(17, 0), 50, cinemaMonCineTarnos, lesEvades, null, false),
                new CinemaSession(null, today.plusDays(1).atTime(20, 0), today.plusDays(1).atTime(22, 30), 60, cinemaMonCineTarnos, forrestGump, null, false),
                new CinemaSession(null, today.plusDays(2).atTime(14, 0), today.plusDays(2).atTime(15, 50), 40, cinemaMonCineDax, laListeDeSchindler, null, false),
                new CinemaSession(null, today.plusDays(2).atTime(18, 0), today.plusDays(2).atTime(21, 0), 70, cinemaMonCineDax, leParrain, null, false),
                new CinemaSession(null, today.plusDays(2).atTime(16, 0), today.plusDays(2).atTime(18, 20), 100, cinemaCGRBayonne, newSpiderMan, null, false),
                new CinemaSession(null, today.plusDays(3).atTime(14, 0), today.plusDays(3).atTime(17, 0), 90, cinemaMonCineAnglet, interstellar, null, false),
                new CinemaSession(null, today.plusDays(3).atTime(20, 0), today.plusDays(3).atTime(22, 0), 60, cinemaMonCineBayonne, lesEvades, null, false)
        ));

        Role roleAdmin = new Role(null, "ROLE_ADMIN", null);
        roleRepository.save(roleAdmin);
        clientService.tryCreateUser("admin", "admin", roleAdmin);

    }
}
