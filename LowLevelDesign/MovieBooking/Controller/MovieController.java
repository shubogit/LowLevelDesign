package MovieBooking.Controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import MovieBooking.Enums.City;
import MovieBooking.Movie.Movie;

public class MovieController {

	Map<City, List<Movie>> cityVsMovie;
	List<Movie> allMovies;


	public MovieController() {
		cityVsMovie = new HashMap<>();
		allMovies = new ArrayList<>();
	}

	public void addMovie(City city, Movie movie) {

		allMovies.add(movie);

		List<Movie> allMovies = cityVsMovie.getOrDefault(city, new ArrayList<>());
		allMovies.add(movie);
		cityVsMovie.put(city, allMovies);

	}


	public List<Movie> getMoviesOfCity(City city) {
		return cityVsMovie.get(city);
	}

	public Movie getMovieByName(String movString) {
		for(Movie movie : allMovies) {
			if(movie.getMovieName() == movString) return movie;
		}
		return null;
	}

	//other features which are related to city - movies 
	//CRUD operations;

}
