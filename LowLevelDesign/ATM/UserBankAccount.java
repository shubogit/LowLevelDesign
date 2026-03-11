package ATM;

public class UserBankAccount {
	
	int bankAccountNumber;
	int balanceAmmount;

	public void withdrawalBalance(int amount) {
		balanceAmmount = balanceAmmount - amount;
	}

	//Extra ..
	public int getBankAccountNumber() {
		return bankAccountNumber;
	}




	public void setBankAccountNumber(int bankAccountNumber) {
		this.bankAccountNumber = bankAccountNumber;
	}




	public int getBalanceAmmount() {
		return balanceAmmount;
	}




	public void setBalanceAmmount(int balanceAmmount) {
		this.balanceAmmount = balanceAmmount;
	}







}
