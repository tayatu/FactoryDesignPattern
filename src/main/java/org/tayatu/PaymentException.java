package org.tayatu;

/**
 * Unchecked exception for all payment-related failures.
 *
 * Using RuntimeException keeps call sites clean while still allowing
 * callers to catch and handle errors explicitly when needed.
 */
public class PaymentException extends RuntimeException {

    private final PaymentType paymentType;

    public PaymentException(String message) {
        super(message);
        this.paymentType = null;
    }

    public PaymentException(String message, PaymentType paymentType) {
        super(message);
        this.paymentType = paymentType;
    }

    public PaymentException(String message, Throwable cause) {
        super(message, cause);
        this.paymentType = null;
    }

    /** Returns the payment type that caused this exception, or null if not applicable. */
    public PaymentType getPaymentType() {
        return paymentType;
    }
}
