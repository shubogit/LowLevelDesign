package ParkingLot;

import ParkingLot.Enums.VehicleType;
import ParkingLot.ParkingSpotManger.ParkingSpotManager;
import ParkingLot.ParkingStratergy.ParkingStartergy;
import ParkingLot.PriceStratergy.PriceStratergy;

public class Enterance {
	ParkingManagerFactory parkingManagerFactory;
	ParkingSpotManager parkingSpotManager;
	PriceStratergy price;
	Ticket ticket;           



	boolean findparkingSpace(VehicleType vehicleType, ParkingStartergy startergy) {

		return false;
	};

	public void bookParkingSpot(Vehicle vehicle) {

	}

	public Ticket gTicket(Vehicle vehiclel) {

		return new Ticket();
	}
}
