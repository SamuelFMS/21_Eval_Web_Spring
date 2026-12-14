package fr.fms.distopia;

import fr.fms.distopia.dao.CinemaRepository;
import fr.fms.distopia.dao.CityRepository;
import fr.fms.distopia.dao.MovieRepository;
import fr.fms.distopia.entities.Cinema;
import fr.fms.distopia.entities.City;
import fr.fms.distopia.entities.Movie;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalTime;

@SpringBootApplication
@RequiredArgsConstructor
public class DistopiaApplication implements CommandLineRunner {
	private final CityRepository cityRepository;
	private final CinemaRepository cinemaRepository;
	private final MovieRepository movieRepository;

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

		Cinema cinemaMonCineAnglet = new Cinema(null, "MonCiné",Anglet, null);
		Cinema cinemaMonCineBayonne = new Cinema(null, "MonCiné",Bayonne, null);
		Cinema cinemaCGRBayonne = new Cinema(null, "CGR",Bayonne, null);
		Cinema cinemaMonCineParis= new Cinema(null, "MonCiné",Paris, null);
		Cinema cinemaMonCineBordeaux= new Cinema(null, "MonCiné",Bordeaux, null);
		Cinema cinemaMonCineTarnos= new Cinema(null, "MonCiné",Tarnos, null);
		Cinema cinemaMonCineDax= new Cinema(null, "MonCiné",Dax, null);
		Cinema cinemaLeVoxParis= new Cinema(null, "Le Vox",Paris, null);
		Cinema cinemaLeRexParis= new Cinema(null, "Le Rex",Paris, null);
		Cinema cinemaLeLuxeParis= new Cinema(null, "Le Luxe",Paris, null);
		Cinema cinemaLePaxParis= new Cinema(null, "Le Pax",Paris, null);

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

		Movie lesEvades = new Movie(null,"Les Évadés", LocalTime.of(2, 0), null);
		Movie leParrain =  new Movie(null,"Le Parrain", LocalTime.of(3, 0), null);
		Movie laListeDeSchindler = new Movie(null,"La Liste de Schindler", LocalTime.of(1, 50), null);
		Movie forrestGump =  new Movie(null,"Forrest Gump", LocalTime.of(2, 30), null);
		Movie newSpiderMan = new Movie(null,"New Spider Man", LocalTime.of(2, 20), null);
		Movie interstellar =  new Movie(null,"Interstellar", LocalTime.of(3, 0), null);
		movieRepository.save(lesEvades);
		movieRepository.save(leParrain);
		movieRepository.save(laListeDeSchindler);
		movieRepository.save(forrestGump);
		movieRepository.save(newSpiderMan);
		movieRepository.save(interstellar);
	}
}
