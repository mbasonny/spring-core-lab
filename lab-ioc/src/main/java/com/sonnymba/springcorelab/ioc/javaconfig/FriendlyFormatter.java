package com.sonnymba.springcorelab.ioc.javaconfig;

public class FriendlyFormatter implements MessageFormatter {

    @Override
    public String format(String recipient) {
        return "Salut " + recipient + " ! On est contents de te voir.";
    }
}
