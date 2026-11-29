package com.sonnymba.springcorelab.ioc.javaconfig;

/** Depends on the MessageFormatter abstraction; knows nothing about Spring. */
public class WelcomeService {

    private final MessageFormatter formatter;

    public WelcomeService(MessageFormatter formatter) {
        this.formatter = formatter;
    }

    public String welcome(String recipient) {
        return formatter.format(recipient);
    }

    public MessageFormatter getFormatter() {
        return formatter;
    }
}
