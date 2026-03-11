package NotificationAlert.Observer;

import NotificationAlert.Observable.IPhoneObservableImpl;
import NotificationAlert.Observable.StockObservable;

public class Store {
	public static void main(String[] args) {
		StockObservable iphonObservable = new IPhoneObservableImpl();

		NotificationAlertObserver observer1 = new EmailObserver("xyz@gmail.com", iphonObservable);
		NotificationAlertObserver observer2 = new EmailObserver("yz@gmail.com", iphonObservable);
		NotificationAlertObserver observer3 = new SMSObserver("12212121", iphonObservable);

		iphonObservable.add(observer3);
		iphonObservable.add(observer2);
		iphonObservable.add(observer1);

		System.out.println("hello");
		// iphonObservable.setStockCount(10);
	}
}
