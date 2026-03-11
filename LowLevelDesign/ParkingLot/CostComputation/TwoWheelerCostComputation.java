package ParkingLot.CostComputation;

import ParkingLot.Ticket;
import ParkingLot.PriceStratergy.PriceStratergy;

public class TwoWheelerCostComputation implements CostComputatuion{
	
	PriceStratergy priceStratergy;
	int costComputed;

	@Override
	public int CostComputation(Ticket ticket) {

		priceStratergy = ticket.getPriceStratergy();

		costComputed = priceStratergy.assignPrice(ticket);

		return costComputed;
	}
}
