package ATM;

public class User {
	String name;
	Card userCard;
	UserBankAccount userBankAccount;

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Card getUserCard() {
		return userCard;
	}
	public void setUserCard(Card userCard) {
		this.userCard = userCard;
	}
	public UserBankAccount getUserBankAccount() {
		return userBankAccount;
	}
	public void setUserBankAccount(UserBankAccount userBankAccount) {
		this.userBankAccount = userBankAccount;
	}


}
