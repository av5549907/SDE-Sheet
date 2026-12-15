package solid.dependencyinversion;

import java.math.BigDecimal;

public class PaymentGatewayResolver {
    private PaymentGateway paymentGateway;

    public PaymentGatewayResolver(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    public void settlePayment(String paymentId, BigDecimal amount){
        System.out.println("Settlement started-------------");
        paymentGateway.processPayment(paymentId,amount);
        System.out.println("Settlement done ----------------");
    }
}
