package ATM.ATMStates;

import ATM.ATM;
import ATM.Card;
import ATM.AmmountWithDraw.FiveHundredCashWithdrawProcessor;
import ATM.AmmountWithDraw.OneHunderedCashWithdrawProcessor;
import ATM.AmmountWithDraw.TwoKWithdrawProcessor;
import ATM.AmmountWithDraw.WithdrawProcessor;


public class CashWithdrawalState extends ATMStates{
	

	public CashWithdrawalState() {
		System.out.println("Please Enter Withdraw ammmount");
	
	}

	@Override
	public void cashWithdrawal(ATM atm, Card card, int witdrawableAmmount) {
		if(witdrawableAmmount > atm.getAtmBalance()) {
			System.out.println("Insufficient Funds");
			exit(atm);
		}else if(witdrawableAmmount > card.getBankBalance()) {
			System.out.println("Insufficient bank balance!");
		}  
		else if(witdrawableAmmount <= atm.getAtmBalance()) {

			card.deductATMBankBalance(witdrawableAmmount);
			atm.deductATMBalance(witdrawableAmmount);

			//Updating count 2000 500 100 notes using chanin of Responsibility to update the ATM balance
			WithdrawProcessor withdrawProcessor = new TwoKWithdrawProcessor(new FiveHundredCashWithdrawProcessor(new OneHunderedCashWithdrawProcessor(null)));
			withdrawProcessor.withdraw(atm, witdrawableAmmount);
			exit(atm);
		}
	}

	@Override
	public void exit(ATM atm) {
		returnCard();
		atm.setCurrentSate(new IdealState());
		System.out.println("Exit!");
	}

	@Override
	public void returnCard() {
		System.out.println("Please collect card!");
	}
}
