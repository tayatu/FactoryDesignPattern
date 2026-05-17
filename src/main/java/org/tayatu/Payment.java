package org.tayatu;

/**
 * Product interface in the Factory Method pattern.
 *
 * All concrete payment providers must implement this contract.
 * Client code depends only on this interface — never on concrete classes.
 */
public interface Payment {

    /**
     * Executes a payment for the given amount (in smallest currency unit, e.g. paise).
     *
     * @param amount positive integer representing the amount to pay
     * @throws PaymentException if the payment cannot be processed
     */
    void pay(int amount);

    /** Human-readable name of this payment provider (used in logs and receipts). */
    String getProviderName();
}
