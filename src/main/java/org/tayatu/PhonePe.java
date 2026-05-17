package org.tayatu;

import java.util.logging.Logger;

/** Concrete Product: PhonePe payment provider. */
public class PhonePe implements Payment {

    private static final Logger log = Logger.getLogger(PhonePe.class.getName());

    @Override
    public void pay(int amount) {
        if (amount <= 0) {
            throw new PaymentException("Amount must be positive, got: " + amount, PaymentType.PHONE_PE);
        }
        log.info(() -> "[PhonePe] Payment of ₹%d processed successfully.".formatted(amount));
    }

    @Override
    public String getProviderName() {
        return "PhonePe";
    }
}
