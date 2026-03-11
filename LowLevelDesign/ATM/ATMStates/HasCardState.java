package ATM.ATMStates;

import ATM.ATM;
import ATM.Card;

public class HasCardState extends ATMStates{

	public HasCardState() {
		System.out.println("Enter Pin Number");
	}


	@Override
	public void authenticatePin(ATM atm, Card card, int pin) {
		boolean isCorrectPIN = card.isCorrectPIN(pin);

		if(isCorrectPIN) {
			atm.setCurrentSate(new SelectOperatoionState());
		}else {
			System.out.println("Incorrect Pin!");
			exit(atm);
		}
	}


	@Override
	public void exit(ATM atm) {
		// TODO Auto-generated method stub
		returnCard();
		atm.setCurrentSate(new IdealState());
		System.out.println("Exit Happens");
	}

	@Override
	public void returnCard() {
		// TODO Auto-generated method stub
		System.out.println("Please collect your card");

	}
}
