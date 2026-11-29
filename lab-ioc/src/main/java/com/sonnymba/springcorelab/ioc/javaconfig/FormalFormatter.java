package com.sonnymba.springcorelab.ioc.javaconfig;

public class FormalFormatter implements MessageFormatter {

    @Override
    public String format(String recipient) {
        return "Bonjour " + recipient + ", bienvenue parmi nous.";
    }
}
