package org.tayatu;

/** Concrete Creator: produces {@link GooglePay} instances. */
public class GooglePayFactory extends PaymentFactory {

    @Override
    public Payment createPayment() {
        return new GooglePay();
    }
}
