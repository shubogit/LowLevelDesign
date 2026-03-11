package MovieBooking.Screen;

import java.util.ArrayList;
import java.util.List;

import MovieBooking.Seats.Seats;

public class Screen {
	 
		List<Seats> seats = new ArrayList<>();
		int screenId;

		public List<Seats> getSeats() {
			return seats;
		}
		public void setSeats(List<Seats> seats) {
			this.seats = seats;
		}
		public int getScreenId() {
			return screenId;
		}
		public void setScreenId(int screenId) {
			this.screenId = screenId;
		}



	
	
}
