package ATM.ATMStates;

import ATM.ATM;
import ATM.Card;
import ATM.Transaction;

public abstract class ATMStates {

	public void insertCard(ATM atm, Card card) {
			System.out.println("OOPS!");
	}

	public void authenticatePin(ATM atm, Card card, int pin) {
		System.out.println("OOPS!");

	}

	public void selectOperation(ATM atm, Card card, Transaction transaction) {
		System.out.println(" Processed!!");
	}
	
	public void cashWithdrawal(ATM atm, Card card, int witdrawableAmmount) {
		System.out.println(" Processed!!");
	}

	public void displayBalance(ATM atm, Card card) {
		System.out.println("DISPLAYED!!");
	}

	public void returnCard() {
		System.out.println("CARD RETURNED!!");
	}

	public void exit(ATM atm) {
		System.out.println("EXITED!");
	}
}
