package fr.fms.distopia;

import fr.fms.distopia.dao.CinemaRepository;
import fr.fms.distopia.dao.CityRepository;
import fr.fms.distopia.entities.Cinema;
import fr.fms.distopia.entities.City;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RequiredArgsConstructor
public class DistopiaApplication implements CommandLineRunner {
	private final CityRepository cityRepository;
	private final CinemaRepository cinemaRepository;

	public static void main(String[] args) {
		SpringApplication.run(DistopiaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		City Anglet = new City(null, "Anglet", null);
		City Bayonne = new City(null, "Bayonne", null);
		cityRepository.save(Anglet);
		cityRepository.save(Bayonne);

		Cinema cinemaMonCineAnglet = new Cinema(null, "MonCiné",Anglet, null);
		Cinema cinemaMonCineBayonne = new Cinema(null, "MonCiné",Bayonne, null);
		Cinema cinemaCGRBayonne = new Cinema(null, "CGR",Bayonne, null);
		cinemaRepository.save(cinemaMonCineAnglet);
		cinemaRepository.save(cinemaMonCineBayonne);
		cinemaRepository.save(cinemaCGRBayonne);
	}
}
