package ATM.ATMStates;


import ATM.ATM;
import ATM.Card;
import ATM.Transaction;

public class SelectOperatoionState extends ATMStates {


	public SelectOperatoionState() {
		showOperation();
	}

	@Override
	public void selectOperation(ATM atm, Card card, Transaction transaction) {
		
		switch (transaction) {
			case CASH_WITHDRAWAL:
				atm.setCurrentSate(new CashWithdrawalState());		
				break;
		
			case BALANCE_CHECK:
				atm.setCurrentSate(new CheckBalanceState());
			default:
				System.out.println("Invalid Operation!");
				break;
		}
	}

	void showOperation() {
		System.out.println("Please select Operation!");
		Transaction.showAllTransactionTypes();
	}

	@Override
	public void exit(ATM atm) {
		returnCard();
		atm.setCurrentSate(new IdealState());
		System.out.println("Exit Happens!");

	}
	@Override
	public void returnCard() {
		System.out.println("Plese Collect your card");
	}
	
}
