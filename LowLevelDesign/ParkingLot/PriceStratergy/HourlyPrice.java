package ParkingLot.PriceStratergy;

import ParkingLot.Ticket;
import ParkingLot.Vehicle;
import ParkingLot.Enums.VehicleType;

public class HourlyPrice implements PriceStratergy{
	
	int time;
	int price;
	Vehicle vehicle;

	public HourlyPrice(int price, Vehicle vehicle) {
		this.price = price;
		this.vehicle = vehicle;
	}



	@Override
	public int assignPrice(Ticket ticket) {
		time = ticket.getVehicleEntryTime();
		vehicle = ticket.getVehicle();

		//curentTime - vehicleEntryTime
		int hours = 12-time;

		// Rate 100/hour - 2W - 200/hour 4W
		if (vehicle.getVehicleType() == VehicleType.TWO_WHEELER) {
			price = hours * 100;
		} else if (vehicle.getVehicleType() == VehicleType.FOUR_WHEELER) {
			price = hours * 200;
		}

		return price;
	
	}
}
