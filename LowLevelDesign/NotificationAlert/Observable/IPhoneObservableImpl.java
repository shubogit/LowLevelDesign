package NotificationAlert.Observable;

import java.util.ArrayList;
import java.util.List;

import NotificationAlert.Observer.NotificationAlertObserver;

public class IPhoneObservableImpl implements StockObservable {

	public List<NotificationAlertObserver> obseverList = new ArrayList<>();
	int stockCount = 0;

	@Override
	public void add(NotificationAlertObserver observer) {
		// TODO Auto-generated method stub
		obseverList.add(observer);
		throw new UnsupportedOperationException("Unimplemented method 'add'");
	}

	@Override
	public void remove(NotificationAlertObserver observer) {
		// TODO Auto-generated method stub
		obseverList.remove(observer);

		throw new UnsupportedOperationException("Unimplemented method 'remove'");
	}

	@Override
	public void notifySubscriber() {
		// TODO Auto-generated method stub
		for(NotificationAlertObserver observer : obseverList) {
			observer.update();
		}
		throw new UnsupportedOperationException("Unimplemented method 'notifySubscriber'");
	}

	@Override
	public void setStockCount(int stockCount) {
		// TODO Auto-generated method stub
		if(stockCount == 0) {
			notifySubscriber();
		}
		stockCount += stockCount;
		throw new UnsupportedOperationException("Unimplemented method 'setStockCount'");
	}

	@Override
	public int getStockCount() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'getStockCount'");
	}

	
}