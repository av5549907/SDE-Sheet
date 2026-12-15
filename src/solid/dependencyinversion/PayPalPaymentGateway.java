package solid.dependencyinversion;

import solid.dependencyinversion.PaymentGateway;

import java.math.BigDecimal;

public class PayPalPaymentGateway implements PaymentGateway {
    @Override
    public void processPayment(String paymentId, BigDecimal amount) {
        System.out.println("paypal proccessed amount : "+amount+ " with payment id "+paymentId);
    }
}
