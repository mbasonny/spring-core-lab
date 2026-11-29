package com.sonnymba.springcorelab.injection.notification;

import org.springframework.stereotype.Service;

/**
 * Constructor injection without any annotation: since Spring 4.3 a single constructor is used
 * automatically. Two Notifier beans exist, the @Primary one (SMS) is injected.
 */
@Service
public class ReceiptService {

    private final Notifier notifier;

    public ReceiptService(Notifier notifier) {
        this.notifier = notifier;
    }

    public String sendReceipt(String customer, long amountXaf) {
        return notifier.send(customer, "Paiement de " + amountXaf + " XAF reçu. Merci !");
    }

    public Notifier getNotifier() {
        return notifier;
    }
}
