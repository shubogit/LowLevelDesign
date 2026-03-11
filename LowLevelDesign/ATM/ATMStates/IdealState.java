package ATM.ATMStates;

import ATM.ATM;
import ATM.Card;

public class IdealState  extends ATMStates{


	@Override
	public void insertCard(ATM atm, Card card) {

			System.out.println("Card Inserted!");
			atm.setCurrentSate(new HasCardState());
		
	}
	
}
