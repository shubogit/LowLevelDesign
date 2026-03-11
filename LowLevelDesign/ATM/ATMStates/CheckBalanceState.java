package ATM.ATMStates;

import ATM.ATM;
import ATM.Card;
public class CheckBalanceState extends ATMStates{
	

@Override
public void displayBalance(ATM atm, Card card) {
	System.out.println(card.getBankBalance());
	exit(atm);
}

@Override
public void exit(ATM atm) {
	atm.setCurrentSate(new IdealState());

}

@Override
public void returnCard() {
	System.out.println("Please collect your card");
}


}
