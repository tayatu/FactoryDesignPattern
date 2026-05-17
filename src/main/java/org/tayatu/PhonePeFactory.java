package org.tayatu;

/** Concrete Creator: produces {@link PhonePe} instances. */
public class PhonePeFactory extends PaymentFactory {

    @Override
    public Payment createPayment() {
        return new PhonePe();
    }
}
