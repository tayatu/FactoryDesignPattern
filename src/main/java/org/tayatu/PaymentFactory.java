package org.tayatu;

import java.util.logging.Logger;

/**
 * Abstract Creator in the Factory Method pattern.
 *
 * Defines the {@link #createPayment()} factory method that subclasses must implement
 * to instantiate the correct concrete {@link Payment} product.
 *
 * Also provides {@link #processPayment(int)} as a template method — it uses
 * the factory method internally, so subclasses get orchestration logic for free
 * without overriding it.
 *
 * Why abstract class and not interface?
 *   The template method {@code processPayment} contains shared orchestration
 *   logic (logging, validation) that every provider needs identically.
 *   An interface default method would work, but abstract class signals more
 *   clearly that subclasses are expected to extend behaviour, not replace it.
 */
public abstract class PaymentFactory {

    private static final Logger log = Logger.getLogger(PaymentFactory.class.getName());

    /**
     * Factory Method — subclasses instantiate and return their specific {@link Payment}.
     *
     * Callers should prefer {@link #processPayment(int)} for full lifecycle handling,
     * or use this directly when only the Payment object is needed.
     */
    public abstract Payment createPayment();

    /**
     * Template Method — orchestrates a full payment lifecycle using the factory method.
     *
     * Sealed with {@code final} so subclasses cannot bypass pre/post-processing steps
     * (logging, future audit hooks, etc.).
     *
     * @param amount positive integer representing the amount to pay (in paise)
     */
    public final void processPayment(int amount) {
        Payment payment = createPayment();
        log.info(() -> "Initiating payment via %s for ₹%d".formatted(payment.getProviderName(), amount));
        payment.pay(amount);
        log.info(() -> "Payment via %s completed.".formatted(payment.getProviderName()));
    }
}
