package org.tayatu;

import java.util.logging.Logger;

/** Concrete Product: Google Pay payment provider. */
public class GooglePay implements Payment {

    private static final Logger log = Logger.getLogger(GooglePay.class.getName());

    @Override
    public void pay(int amount) {
        if (amount <= 0) {
            throw new PaymentException("Amount must be positive, got: " + amount, PaymentType.GOOGLE_PAY);
        }
        log.info(() -> "[GooglePay] Payment of ₹%d processed successfully.".formatted(amount));
    }

    @Override
    public String getProviderName() {
        return "Google Pay";
    }
}
