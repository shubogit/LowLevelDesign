package MovieBooking.Controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import MovieBooking.Enums.City;
import MovieBooking.Movie.Movie;
import MovieBooking.Show.Show;
import MovieBooking.Theater.Theater;

public class TheaterController {
	Map<City, List<Theater>> cityTheaMap; // new HashMap<>();
	List<Theater> allTheaters; // = new ArrayList<>();

	public TheaterController() {
		cityTheaMap = new HashMap<>();
		allTheaters = new ArrayList<>();

	}

	public void addTheater(City city, Theater theater) {

		allTheaters.add(theater);

		List<Theater> theaters = cityTheaMap.getOrDefault(city, new ArrayList<>());
		theaters.add(theater);
		cityTheaMap.put(city, theaters);

	}

	public Map<Theater, List<Show>> getAllShow(City city, Movie movie) {
		
		Map<Theater, List<Show>> theaterShowMap = new HashMap<>();
		List<Theater> theaters = cityTheaMap.get(city);


		for(Theater th : theaters) {
			
			List<Show> shows = th.getMovieList();
			List<Show> getMovieShows = new ArrayList<>();

			for(Show show : shows) {
					Movie shMovie = show.getMovie();
					if(shMovie.getMovieId() == movie.getMovieId()) {
						getMovieShows.add(show);
					}
			}

			theaterShowMap.put(th, getMovieShows);
		}


		return theaterShowMap;
	}



	
}
