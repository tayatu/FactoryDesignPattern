package org.tayatu;

import java.util.logging.Logger;

/**
 * Entry point demonstrating all usage patterns of the Factory Method design.
 *
 * Pattern participants recap:
 *   Product         → Payment (interface)
 *   ConcreteProduct → GooglePay, PhonePe, PayTM
 *   Creator         → PaymentFactory (abstract class with factory method + template method)
 *   ConcreteCreator → GooglePayFactory, PhonePeFactory, PayTMFactory
 *   Registry        → PaymentFactoryRegistry (maps PaymentType → PaymentFactory)
 */
public class Main {

    private static final Logger log = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {

        // ── 1. Full lifecycle via template method ─────────────────────────────
        // processPayment() calls createPayment() internally (Factory Method),
        // then handles logging and future hooks around pay().
        log.info("=== Template Method via Factory ===");
        PaymentFactory googlePayFactory = PaymentFactoryRegistry.getFactory(PaymentType.GOOGLE_PAY);
        googlePayFactory.processPayment(500);

        // ── 2. Factory-only: get the Payment object and drive it yourself ─────
        // Use this when you need the Payment object directly (e.g. to pass it
        // to another service or store a reference).
        log.info("=== Direct product usage ===");
        PaymentFactory phonePeFactory = PaymentFactoryRegistry.getFactory(PaymentType.PHONE_PE);
        Payment phonePe = phonePeFactory.createPayment();
        phonePe.pay(200);

        // ── 3. One-liner via registry convenience method ──────────────────────
        // Useful when the factory itself is not needed, only the product.
        log.info("=== Convenience createPayment() ===");
        Payment paytm = PaymentFactoryRegistry.createPayment(PaymentType.PAYTM);
        paytm.pay(1000);

        // ── 4. Runtime extensibility ──────────────────────────────────────────
        // Register a new/decorated provider without touching any existing class.
        // This demonstrates the Open/Closed Principle.
        log.info("=== Runtime registration of a new provider ===");
        PaymentFactoryRegistry.register(PaymentType.GOOGLE_PAY, new PaymentFactory() {
            @Override
            public Payment createPayment() {
                // Could wrap GooglePay with retry/circuit-breaker logic here.
                return new GooglePay();
            }
        });
        PaymentFactoryRegistry.getFactory(PaymentType.GOOGLE_PAY).processPayment(750);

        // ── 5. Exception handling ─────────────────────────────────────────────
        log.info("=== Exception handling for invalid amount ===");
        try {
            PaymentFactoryRegistry.createPayment(PaymentType.PHONE_PE).pay(-50);
        } catch (PaymentException e) {
            log.warning("Caught expected error: " + e.getMessage());
        }
    }
}
