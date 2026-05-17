package org.tayatu;

import java.util.EnumMap;
import java.util.Map;

/**
 * Registry that maps {@link PaymentType} values to their {@link PaymentFactory}.
 *
 * This is the single entry-point clients use to obtain a factory — they never
 * reference concrete factory or product classes directly.
 *
 * Extensibility (Open/Closed Principle):
 *   Call {@link #register(PaymentType, PaymentFactory)} at application startup to add
 *   a new provider without touching any existing class.
 *
 *   Example:
 *   <pre>
 *     PaymentFactoryRegistry.register(PaymentType.RAZORPAY, new RazorPayFactory());
 *   </pre>
 */
public final class PaymentFactoryRegistry {

    // EnumMap is faster than HashMap for enum keys and guarantees insertion order.
    private static final Map<PaymentType, PaymentFactory> registry = new EnumMap<>(PaymentType.class);

    static {
        registry.put(PaymentType.GOOGLE_PAY, new GooglePayFactory());
        registry.put(PaymentType.PHONE_PE,   new PhonePeFactory());
        registry.put(PaymentType.PAYTM,      new PayTMFactory());
    }

    // Utility class — prevent instantiation.
    private PaymentFactoryRegistry() {}

    /**
     * Registers (or replaces) the factory for the given payment type.
     * Thread-safety is the caller's responsibility in multi-threaded startup scenarios.
     *
     * @param type    non-null payment type
     * @param factory non-null factory implementation
     */
    public static void register(PaymentType type, PaymentFactory factory) {
        if (type == null || factory == null) {
            throw new PaymentException("PaymentType and PaymentFactory must not be null");
        }
        registry.put(type, factory);
    }

    /**
     * Returns the factory registered for the given type.
     *
     * @param type non-null payment type
     * @throws PaymentException if no factory is registered for {@code type}
     */
    public static PaymentFactory getFactory(PaymentType type) {
        if (type == null) {
            throw new PaymentException("PaymentType must not be null");
        }
        PaymentFactory factory = registry.get(type);
        if (factory == null) {
            // This should only happen if a new enum constant is added without registering a factory.
            throw new PaymentException("No factory registered for payment type: " + type, type);
        }
        return factory;
    }

    /**
     * Convenience method: resolves the factory and creates a {@link Payment} in one call.
     *
     * @param type non-null payment type
     * @return a new {@link Payment} instance for the requested provider
     */
    public static Payment createPayment(PaymentType type) {
        return getFactory(type).createPayment();
    }
}
