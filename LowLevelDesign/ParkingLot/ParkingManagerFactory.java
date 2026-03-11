package ParkingLot;

import ParkingLot.Enums.VehicleType;
import ParkingLot.ParkingSpotManger.FourWheelerManager;
import ParkingLot.ParkingSpotManger.ParkingSpotManager;
import ParkingLot.ParkingSpotManger.TwoWheelerManager;

public class ParkingManagerFactory {
	

	ParkingSpotManager parkingSpotManager;

	
	public ParkingSpotManager getManager(Vehicle vehicle) {
		if(vehicle.vehicleType == VehicleType.TWO_WHEELER) {
			parkingSpotManager = new TwoWheelerManager();

		}else if(vehicle.vehicleType == VehicleType.FOUR_WHEELER) {
			parkingSpotManager = new FourWheelerManager();
		}

		return parkingSpotManager;
	}

	
}
