package com.sonnymba.springcorelab.injection.car;

/** Common view of the five car variants, each wired with a different injection technique. */
public interface Vehicle {

    Specification getSpecification();

    String describe();
}
