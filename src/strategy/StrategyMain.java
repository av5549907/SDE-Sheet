package strategy;

public class StrategyMain {

    public static void main(String[] args) {
        PaymentService paymentService=new PaymentService(new UpiPaymentStrategy());
        PaymentService paymentService1=new PaymentService(new NetBankingStrategy());
        paymentService.processPayment(1000);
        paymentService1.processPayment(500);
    }
}
