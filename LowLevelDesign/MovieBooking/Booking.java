package MovieBooking;

import java.util.ArrayList;
import java.util.List;

import MovieBooking.Seats.Seats;
import MovieBooking.Show.Show;

public class Booking {
	Show show;
	List<Seats> bookedSeats = new ArrayList<>();
	Payment payment;
	public Show getShow() {
		return show;
	}
	public void setShow(Show show) {
		this.show = show;
	}
	public List<Seats> getBookedSeats() {
		return bookedSeats;
	}
	public void setBookedSeats(List<Seats> bookedSeats) {
		this.bookedSeats = bookedSeats;
	}
	public Payment getPayment() {
		return payment;
	}
	public void setPayment(Payment payment) {
		this.payment = payment;
	}

}
