package solid.dependencyinversion;

import java.math.BigDecimal;

public class ApplePayGateWay implements PaymentGateway {
    @Override
    public void processPayment(String paymentId, BigDecimal amount) {
        System.out.println("apple pay proccessed amount : "+amount+ " with payment id "+paymentId);

    }
}
