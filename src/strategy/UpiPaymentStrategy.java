package strategy;

public class UpiPaymentStrategy implements PaymentStrategy{
    @Override
    public void pay(double amount) {
        System.out.println("Payment done : "+amount+" using UPI");
    }
}
