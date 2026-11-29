package com.sonnymba.springcorelab.injection.notification;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

/** @Qualifier overrides @Primary: fraud alerts must go by e-mail. */
@Service
public class FraudAlertService {

    private final Notifier notifier;

    public FraudAlertService(@Qualifier("emailNotifier") Notifier notifier) {
        this.notifier = notifier;
    }

    public String alert(String customer) {
        return notifier.send(customer, "Connexion inhabituelle détectée sur votre compte.");
    }

    public Notifier getNotifier() {
        return notifier;
    }
}
