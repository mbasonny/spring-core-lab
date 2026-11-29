package com.sonnymba.springcorelab.injection.notification;

/** Sends a message to a customer. Several implementations exist, hence the need to choose. */
public interface Notifier {

    String channel();

    String send(String recipient, String message);
}
