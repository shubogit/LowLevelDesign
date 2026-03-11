package ATM.AmmountWithDraw;

import ATM.ATM;

public class WithdrawProcessor {
	
	WithdrawProcessor nextWithdrawProcessor;

	WithdrawProcessor(WithdrawProcessor next) {
		this.nextWithdrawProcessor = next;
	}

	public void withdraw(ATM atm, int remainingAmmount) {

		if(nextWithdrawProcessor != null) {
			nextWithdrawProcessor.withdraw(atm, remainingAmmount);
		}

	}
}
