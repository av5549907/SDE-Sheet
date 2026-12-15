package objerver.observer;

import objerver.observable.StockObservable;

public class MobileNotificationObserver implements Observer{

    String mobileNo;
    StockObservable stockObservable;

    public MobileNotificationObserver(String mobileNo, StockObservable stockObservable) {
        this.mobileNo = mobileNo;
        this.stockObservable = stockObservable;
    }

    @Override
    public void update() {
        sendMessageOnMobile(mobileNo,"Product is available now");
    }

    public void sendMessageOnMobile(String mobileNo,String msg){
        System.out.println("Message sent on mobile number : "+mobileNo);

    }
}
