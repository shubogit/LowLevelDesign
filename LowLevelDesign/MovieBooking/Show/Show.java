package MovieBooking.Show;

import java.util.ArrayList;
import java.util.List;

import MovieBooking.Movie.Movie;
import MovieBooking.Screen.Screen;
import MovieBooking.Seats.Seats;

public class Show {
	Movie movie;
	Screen Screen;
	int showStartTime;
	int showId;
	List<Integer> bookedSeats;
	
	public Show(Movie movie, int showId, int showStartTime, Screen screen, List<Integer> bookedSeats) {
		this.movie = movie;
		this.showId = showId;
		this.showStartTime = showStartTime;
		this.Screen = screen;
		this.bookedSeats = bookedSeats;
	}

	public List<Integer> getBookedSeats() {
		return bookedSeats;
	}
	public void setBookedSeats(List<Integer> bookedSeats) {
		this.bookedSeats = bookedSeats;
	}
	public Movie getMovie() {
		return movie;
	}
	public void setMovie(Movie movie) {
		this.movie = movie;
	}
	public Screen getScreen() {
		return Screen;
	}
	public void setScreen(Screen screen) {
		Screen = screen;
	}
	public int getShowStartTime() {
		return showStartTime;
	}
	public void setShowStartTime(int showStartTime) {
		this.showStartTime = showStartTime;
	}
	public int getShowId() {
		return showId;
	}
	public void setShowId(int showId) {
		this.showId = showId;
	}

}
