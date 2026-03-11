package MovieBooking;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


import MovieBooking.Controller.MovieController;
import MovieBooking.Controller.TheaterController;
import MovieBooking.Enums.City;
import MovieBooking.Enums.SeatCategory;
import MovieBooking.Movie.Movie;
import MovieBooking.Screen.Screen;
import MovieBooking.Seats.Seats;
import MovieBooking.Show.Show;
import MovieBooking.Theater.Theater;

public class BookMyShow {

	TheaterController theaterController;
	MovieController movieController;

	BookMyShow() {
		theaterController = new TheaterController();
		movieController = new MovieController();
	}

	public static void main(String args[]) {

		BookMyShow bookMyShow = new BookMyShow();

		bookMyShow.initialize();

		// user1
		bookMyShow.createBooking(City.BLR, "BAAHUBALI");
		// user2
		//bookMyShow.createBooking(City.BLR, "BAAHUBALI");

	}

	private void initialize() {

		// create movies
		createMovies();

		// create theater with screens, seats and shows
		createTheatre();
	}


	private void createBooking(City userCity, String movieName) {
		// 1. search movie by my location
		List<Movie> movies = movieController.getMoviesOfCity(userCity);



		// 2. select the movie which you want to see. i want to see Baahubali
		Movie interestedMovie = null;
		for (Movie movie : movies) {

			if ((movie.getMovieName()).equals(movieName)) {
				interestedMovie = movie;
			}
		}



		// 3. get all show of this movie in Bangalore location
		Map<Theater, List<Show>> showsTheatreWise = theaterController.getAllShow(userCity, interestedMovie);




		// 4. select the particular show user is interested in
		Map.Entry<Theater, List<Show>> entry = showsTheatreWise.entrySet().iterator().next();
		List<Show> runningShows = entry.getValue();
		Show interestedShow = runningShows.get(0);





		// 5. select the seat
		int seatNumber = 30;
		List<Integer> bookedSeats = interestedShow.getBookedSeats();
		if (!bookedSeats.contains(seatNumber)) {
			bookedSeats.add(seatNumber);
			// startPayment
			Booking booking = new Booking();
			List<Seats> myBookedSeats = new ArrayList<>();
			for (Seats screenSeat : interestedShow.getScreen().getSeats()) {
				if (screenSeat.getSeatId() == seatNumber) {
					myBookedSeats.add(screenSeat);
				}
			}
			booking.setBookedSeats(myBookedSeats);
			booking.setShow(interestedShow);
		} else {
			// throw exception
			System.out.println("seat already booked, try again");
			return;
		}

		System.out.println("BOOKING SUCCESSFUL");

	}





	// creating 2 theatre
	private void createTheatre() {

		  Movie avengerMovie = movieController.getMovieByName("AVENGERS");
      Movie baahubali = movieController.getMovieByName("BAAHUBALI");

			


		Theater theater = new Theater();
		theater.setAddress("ECITY");
		theater.setCity(City.BLR);
		theater.setTheaterId(1);
		
		List<Show> mShows = new ArrayList<>();
		Show show1 = new Show(avengerMovie, 1, 12, null, null);
		Show show2 = new Show(baahubali, 2, 14, null, null);
		mShows.add(show2);
		mShows.add(show1);

		theater.setMovieList(mShows);
		theater.setScreenList(createScreen());


		theaterController.addTheater(City.BLR, theater);
		

	}
	
	private List<Screen> createScreen() {

		List<Screen> screens = new ArrayList<>();
		Screen screen = new Screen();
		screen.setScreenId(1);
		screen.setSeats(createSeats());

		screens.add(screen);

		return screens;
	}

	// private Show createShows(int showId, Screen screen, Movie movie, int showStartTime){


		
	// 	return;
	// }

	// creating 100 seats
	private List<Seats> createSeats() {

		List<Seats> list = new ArrayList<>();

		for(int i = 1; i < 40; i++) {
			Seats seats = new Seats();
			seats.setRow(7);
			seats.setSeatCategory(SeatCategory.PLATINUM);
			seats.setSeatId(1);
			list.add(seats);
		}
		return list;
	}

	private void createMovies() {

		Movie movie = new Movie();
		movie.setMovieDuration("3");
		movie.setMovieId("1");
		movie.setMovieName("BAAHUBALI");

		Movie movie1 = new Movie();
		movie.setMovieDuration("3");
		movie.setMovieId("0");
		movie.setMovieName("XYZ");

		movieController.addMovie(City.BLR, movie);
		movieController.addMovie(City.BLR, movie1);

	}

}
