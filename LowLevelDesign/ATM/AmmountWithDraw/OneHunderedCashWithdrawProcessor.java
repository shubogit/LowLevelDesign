package ATM.AmmountWithDraw;

import ATM.ATM;

public class OneHunderedCashWithdrawProcessor extends WithdrawProcessor{

	public OneHunderedCashWithdrawProcessor(WithdrawProcessor next) {
		super(next);
	}

	@Override
	public void withdraw(ATM atm, int remainingAmmount) {

		int req = remainingAmmount / 100;
		int bal = remainingAmmount % 100;

		if (req <= atm.getNumberOf100notes()) {
			atm.deduct100Notes(req);
		} else if (req > atm.getNumberOf100notes()) {
			atm.deduct100Notes(atm.getNumberOf100notes());
			bal = bal + ((remainingAmmount - atm.getNumberOf100notes()) * 100);
		}

		if (bal != 0) {
			System.out.println("Unable to Process completely!");
		}else {
			System.out.println("Processed completely!");
		}

	}
	
}
