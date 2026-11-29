package com.sonnymba.springcorelab.ioc.xml;

/** A plain JavaBean: no Spring import at all. The container configures it from XML. */
public class Greeting {

    private String message;
    private String city;

    public void setMessage(String message) {
        this.message = message;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String render() {
        return message + " — " + city;
    }

    @Override
    public String toString() {
        return "Greeting{message='" + message + "', city='" + city + "'}";
    }
}
