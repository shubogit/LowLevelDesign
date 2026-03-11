package ParkingLot;

import ParkingLot.ParkingSpot.ParkingSpot;
import ParkingLot.PriceStratergy.PriceStratergy;

public class Ticket {

	int vehicleEntryTime;
	ParkingSpot parkingSpot;
	Vehicle vehicle;
	PriceStratergy priceStratergy;


	public PriceStratergy getPriceStratergy() {
		return priceStratergy;
	}
	public void setPriceStratergy(PriceStratergy priceStratergy) {
		this.priceStratergy = priceStratergy;
	}
	public int getVehicleEntryTime() {
		return vehicleEntryTime;
	}
	public void setVehicleEntryTime(int vehicleEntryTime) {
		this.vehicleEntryTime = vehicleEntryTime;
	}
	public ParkingSpot getParkingSpot() {
		return parkingSpot;
	}
	public void setParkingSpot(ParkingSpot parkingSpot) {
		this.parkingSpot = parkingSpot;
	}
	public Vehicle getVehicle() {
		return vehicle;
	}
	public void setVehicle(Vehicle vehicle) {
		this.vehicle = vehicle;
	}



	
}
