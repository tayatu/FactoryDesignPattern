package org.tayatu;

/**
 * Type-safe enumeration of supported payment providers.
 *
 * Adding a new provider requires:
 *   1. A new constant here
 *   2. A concrete Payment implementation
 *   3. A concrete PaymentFactory implementation
 *   4. Registration in PaymentFactoryRegistry
 *
 * Nothing else in the codebase needs to change (Open/Closed Principle).
 */
public enum PaymentType {
    GOOGLE_PAY,
    PHONE_PE,
    PAYTM
}
