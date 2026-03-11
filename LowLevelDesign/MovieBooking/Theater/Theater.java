package MovieBooking.Theater;

import java.util.ArrayList;
import java.util.List;

import MovieBooking.Enums.City;
import MovieBooking.Screen.Screen;
import MovieBooking.Show.Show;

public class Theater {

	int theaterId;
	City city;
	String address;
	List<Show> movieList = new ArrayList<>();
	List<Screen> screenList = new ArrayList<>();
	
	public int getTheaterId() {
		return theaterId;
	}
	public void setTheaterId(int theaterId) {
		this.theaterId = theaterId;
	}
	public City getCity() {
		return city;
	}
	public void setCity(City city) {
		this.city = city;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public List<Show> getMovieList() {
		return movieList;
	}
	public void setMovieList(List<Show> movieList) {
		this.movieList = movieList;
	}
	public List<Screen> getScreenList() {
		return screenList;
	}
	public void setScreenList(List<Screen> screenList) {
		this.screenList = screenList;
	}
}
