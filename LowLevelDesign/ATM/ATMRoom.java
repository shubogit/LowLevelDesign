package ATM;

public class ATMRoom {
	ATM atm;
	User user;

	public static void main(String[] args) {
		ATMRoom atmRoom = new ATMRoom();
		atmRoom.init();



		atmRoom.atm.printCurrentATMStatus();
		atmRoom.atm.getCurrentSate().insertCard(atmRoom.atm, atmRoom.user.userCard);
		atmRoom.atm.getCurrentSate().authenticatePin(atmRoom.atm, atmRoom.user.userCard, 123123);
		atmRoom.atm.getCurrentSate().selectOperation(atmRoom.atm, atmRoom.user.userCard, Transaction.CASH_WITHDRAWAL);
		atmRoom.atm.getCurrentSate().cashWithdrawal(atmRoom.atm, atmRoom.user.userCard, 3500);
		atmRoom.atm.printCurrentATMStatus();












	}

	private void init() {
		// TODO Auto-generated method stub
		
		atm = ATM.getATMObject();
		atm.setATMBalance(3500, 1, 2, 5);

		//User
		this.user = createUser();
	}

	private User createUser() {
		User user = new User();
		user.setName("POPoye");
		user.setUserCard(createCard());
		user.setUserBankAccount(createBankAccount());
		return user;
	}

	private Card createCard() {
		// TODO Auto-generated method stub
		Card card = new Card();
		card.setBankAccount(createBankAccount());
		return card;
	}

	private UserBankAccount createBankAccount() {

		UserBankAccount userBankAccount = new UserBankAccount();
		userBankAccount.setBalanceAmmount(3000);
		return userBankAccount;
	}
}
