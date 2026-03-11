package ATM.AmmountWithDraw;

import ATM.ATM;

public class TwoKWithdrawProcessor extends WithdrawProcessor{

	
	public TwoKWithdrawProcessor(WithdrawProcessor next) {

		super(next);

	}

	@Override
	public void withdraw(ATM atm, int remainingAmmount) {
		
		int req = remainingAmmount/2000;
		int bal = remainingAmmount%2000;


		if(req <= atm.getNumberOf2Knotes()) {
			atm.deduct2KNotes(req);
		} 
		else if(req > atm.getNumberOf2Knotes()) {
			atm.deduct2KNotes(atm.getNumberOf2Knotes());
			bal = bal + ((req-atm.getNumberOf2Knotes())*2000);
		}

		//pass it to WithdrawProcessor to further handle this... ammount
		if(bal != 0) {
			super.withdraw(atm, bal);
		}
	}
	

}
