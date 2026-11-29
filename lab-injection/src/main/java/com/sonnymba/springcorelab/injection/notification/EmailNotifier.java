package com.sonnymba.springcorelab.injection.notification;

import org.springframework.stereotype.Component;

/** Sandbox e-mail adapter, registered under the explicit name "emailNotifier". */
@Component("emailNotifier")
public class EmailNotifier implements Notifier {

    @Override
    public String channel() {
        return "E-mail";
    }

    @Override
    public String send(String recipient, String message) {
        return "[E-mail sandbox → " + recipient + "] " + message;
    }
}
