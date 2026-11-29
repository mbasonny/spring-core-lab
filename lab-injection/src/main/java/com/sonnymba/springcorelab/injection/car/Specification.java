package com.sonnymba.springcorelab.injection.car;

/** Value object configured through setters by the XML files of this module. */
public class Specification {

    private String make;
    private String model;

    public void setMake(String make) {
        this.make = make;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getMake() { return make; }
    public String getModel() { return model; }

    @Override
    public String toString() {
        return make + " " + model;
    }
}
