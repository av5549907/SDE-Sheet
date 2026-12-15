package solid.dependencyinversion;

import java.math.BigDecimal;

public class DependencyInversionPrinciple {
    public static void main(String[] args) {

        PaymentGateway paypal=new PayPalPaymentGateway();
        PaymentGatewayResolver resolver=new PaymentGatewayResolver(paypal);
        resolver.settlePayment("1245",new BigDecimal(89.0));

        PaymentGateway apple=new PayPalPaymentGateway();
        PaymentGatewayResolver resolver1=new PaymentGatewayResolver(apple);
        resolver1.settlePayment("1245",new BigDecimal(189.0));

    }
}
