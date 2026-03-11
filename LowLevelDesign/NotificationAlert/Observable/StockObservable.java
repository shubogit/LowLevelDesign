package NotificationAlert.Observable;

import NotificationAlert.Observer.NotificationAlertObserver;

public interface StockObservable {
	public void add(NotificationAlertObserver observer);
	public void remove(NotificationAlertObserver observer);
	public void notifySubscriber();
	public void setStockCount(int stockCount);
	public int getStockCount();
} 