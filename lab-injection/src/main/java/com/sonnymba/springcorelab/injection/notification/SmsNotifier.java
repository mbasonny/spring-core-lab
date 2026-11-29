package com.sonnymba.springcorelab.injection.notification;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

/** Sandbox SMS adapter. @Primary: chosen when an injection point does not say which Notifier it wants. */
@Component
@Primary
public class SmsNotifier implements Notifier {

    @Override
    public String channel() {
        return "SMS";
    }

    @Override
    public String send(String recipient, String message) {
        return "[SMS sandbox → " + recipient + "] " + message;
    }
}
