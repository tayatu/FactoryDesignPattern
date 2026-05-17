package org.tayatu;

/** Concrete Creator: produces {@link PayTM} instances. */
public class PayTMFactory extends PaymentFactory {

    @Override
    public Payment createPayment() {
        return new PayTM();
    }
}
