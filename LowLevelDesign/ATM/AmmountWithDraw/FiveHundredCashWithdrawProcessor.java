package ATM.AmmountWithDraw;

import ATM.ATM;

public class FiveHundredCashWithdrawProcessor extends WithdrawProcessor{
	
	public FiveHundredCashWithdrawProcessor(WithdrawProcessor next) {
		super(next);
	}

	@Override
	public void withdraw(ATM atm, int remainingAmmount) {
		
		int req = remainingAmmount/500;
		int bal = remainingAmmount%500;

		if(req <= atm.getNumberOf500notes()) {
			atm.deduct500Notes(req);
		}else if(req > atm.getNumberOf500notes()){
			atm.deduct500Notes(atm.getNumberOf500notes());
			bal = bal + (req-atm.getNumberOf500notes())*500;
		}

		if(bal != 0) {
			super.withdraw(atm, bal);
		}
		
	}
}
