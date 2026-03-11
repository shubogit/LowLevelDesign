package ATM;

public enum Transaction {
	CASH_WITHDRAWAL,
	BALANCE_CHECK;

	public static void showAllTransactionTypes() {

		for(Transaction type: Transaction.values()) {
			System.out.println(type.name());
		}
	}
}
