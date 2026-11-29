package com.sonnymba.springcorelab.injection.notification;

import org.springframework.beans.factory.annotation.Autowired;

/**
 * Field injection — shown as a counter-example. It works inside the container, but the
 * dependency is invisible from the outside: {@code new LegacyReceiptService()} compiles and
 * then fails with a NullPointerException, and a unit test needs reflection to set the field.
 * <p>
 * Deliberately NOT annotated with @Service, so the component scan ignores it.
 */
public class LegacyReceiptService {

    @Autowired
    private Notifier notifier;

    public String sendReceipt(String customer, long amountXaf) {
        return notifier.send(customer, "Paiement de " + amountXaf + " XAF reçu.");
    }
}
