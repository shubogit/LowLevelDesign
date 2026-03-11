package ATM;

public class Card {
	 private int CVV;
	 private int expiryDate;
	 private int cardNumber;
	 private int PIN_NUMBER = 123123;
	 private UserBankAccount userBankAccount;
	     //BankAccount

	public boolean isCorrectPIN(int pin) {
		if(pin == PIN_NUMBER) return true;

		return false;
	}


	


	public void deductATMBankBalance(int ammount) {
		userBankAccount.withdrawalBalance(ammount);
	}
			
	public int getBankBalance() {
		return userBankAccount.balanceAmmount;
	}	

	public void setBankAccount(UserBankAccount bankAccount) {
		this.userBankAccount = bankAccount;
	}

}
