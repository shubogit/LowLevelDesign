package NotificationAlert.Observer;


import NotificationAlert.Observable.StockObservable;

public class SMSObserver implements NotificationAlertObserver{
	StockObservable obsevable;
	String phoneNo;

	public SMSObserver(String phoneNo, StockObservable stockObservable ) {
		this.obsevable = stockObservable;
		this.phoneNo = phoneNo;
	}

	@Override
	public void update() {
		// TODO Auto-generated method stub

		sendMessage("99999929", "Item in Stock!");



		throw new UnsupportedOperationException("Unimplemented method 'update'");
	}

	public void sendMessage(String phone, String msg) {
		System.out.println("Message Sent to" + phone);
	}

}