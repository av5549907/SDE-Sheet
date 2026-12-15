package objerver.observer;

import objerver.observable.StockObservable;

public class EmailNotificationObserver implements Observer{

    public String email;
    public StockObservable stockObservable;

    public EmailNotificationObserver(String email, StockObservable stockObservable) {
        this.email = email;
        this.stockObservable = stockObservable;
    }

    @Override
    public void update() {
        sendMail(email,"product is in stock ,hurry up");
    }


    private void sendMail(String email,String msg){
        System.out.println("Email sent to : "+ email);
        System.out.println(msg);
    }
}
