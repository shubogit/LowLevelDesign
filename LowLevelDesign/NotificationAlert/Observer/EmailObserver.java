package NotificationAlert.Observer;

import NotificationAlert.Observable.StockObservable;

public class EmailObserver implements NotificationAlertObserver {

	String emailId;
	StockObservable obsevable;

	public EmailObserver(String email, StockObservable obs) {
		this.emailId = email;
		this.obsevable = obs;
	} 

	@Override
	public void update() {
		// TODO Auto-generated method stub
		sendEmail(emailId, "Item in stock!");

		throw new UnsupportedOperationException("Unimplemented method 'update'");
	}

	public void sendEmail(String email, String msg) {
		System.out.println("Email Sent to" +email);
	}
	
}
