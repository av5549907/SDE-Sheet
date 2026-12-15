package strategy;

public class NetBankingStrategy implements PaymentStrategy{
    @Override
    public void pay(double amount) {
        System.out.println("Netbanking :"+amount+" using net banking");
    }
}
