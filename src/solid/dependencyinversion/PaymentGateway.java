package solid.dependencyinversion;

import java.math.BigDecimal;

public interface PaymentGateway {
    public void processPayment(String paymentId, BigDecimal amount);
}
