package ParkingLot.CostComputation;

import ParkingLot.Ticket;
import ParkingLot.PriceStratergy.PriceStratergy;

public class FourWheelerCostComputation implements CostComputatuion {
	
	PriceStratergy priceStratergy;
	int costComputed;

	@Override
	public int CostComputation(Ticket ticket) {

			priceStratergy = ticket.getPriceStratergy();

			costComputed = priceStratergy.assignPrice(ticket);


		return costComputed;
		// TODO Auto-generated method stub
	}
}
