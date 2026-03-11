package ParkingLot;

import ParkingLot.CostComputation.CostComputatuion;
import ParkingLot.CostComputation.FourWheelerCostComputation;
import ParkingLot.CostComputation.TwoWheelerCostComputation;
import ParkingLot.Enums.VehicleType;
import ParkingLot.ParkingSpotManger.ParkingSpotManager;

public class ExitGate {

	Ticket ticket;
	ParkingManagerFactory parkingManagerFactory;
	CostComputatuion costComputatuion;
	ParkingSpotManager parkingSpotManager;
	int billPrice;

	public int parkingBill(Ticket ticket) {

		//add code for parkingManagerFactor assigning 2/4 wheeler to respective managers 
		//the specifice manger would then update the  spots as empty;  

		Vehicle vehicle = ticket.getVehicle();
		if(vehicle.vehicleType == VehicleType.TWO_WHEELER) {
			costComputatuion = new TwoWheelerCostComputation();
			billPrice = costComputatuion.CostComputation(ticket);
		}else if(vehicle.getVehicleType() == VehicleType.FOUR_WHEELER) {
			costComputatuion = new FourWheelerCostComputation();
			billPrice = costComputatuion.CostComputation(ticket);

		}
		
		return billPrice;

	}

}
