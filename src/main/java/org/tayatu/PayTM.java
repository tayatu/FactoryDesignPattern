package org.tayatu;

import java.util.logging.Logger;

/** Concrete Product: PayTM payment provider. */
public class PayTM implements Payment {

    private static final Logger log = Logger.getLogger(PayTM.class.getName());

    @Override
    public void pay(int amount) {
        if (amount <= 0) {
            throw new PaymentException("Amount must be positive, got: " + amount, PaymentType.PAYTM);
        }
        log.info(() -> "[PayTM] Payment of ₹%d processed successfully.".formatted(amount));
    }

    @Override
    public String getProviderName() {
        return "PayTM";
    }
}
