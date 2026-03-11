package ParkingLot.ParkingSpot;

import ParkingLot.Vehicle;
import ParkingLot.PriceStratergy.PriceStratergy;

public class ParkingSpot {
	int spotId;
	boolean isSpotEmpty;
	Vehicle vehicle;
	PriceStratergy price;

	
	public ParkingSpot(Vehicle vehicle) {

	}

	public int getSpotId() {
		return spotId;
	}
	public void setSpotId(int spotId) {
		this.spotId = spotId;
	}
	public boolean isSpotEmpty() {
		return isSpotEmpty;
	}
	public void setSpotEmpty(boolean isSpotEmpty) {
		this.isSpotEmpty = isSpotEmpty;
	}
	public Vehicle getVehicle() {
		return vehicle;
	}
	public void setVehicle(Vehicle vehicle) {
		this.vehicle = vehicle;
	}
	public PriceStratergy getPrice() {
		return price;
	}
	public void setPrice(PriceStratergy price) {
		this.price = price;
	}

	
}
