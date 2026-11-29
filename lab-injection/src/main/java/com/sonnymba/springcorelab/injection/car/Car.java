package com.sonnymba.springcorelab.injection.car;

import java.util.Objects;

/** Constructor injection: the dependency is mandatory and the field can be final. */
public class Car implements Vehicle {

    private final Specification specification;

    public Car(Specification specification) {
        this.specification = Objects.requireNonNull(specification, "specification");
    }

    @Override
    public Specification getSpecification() {
        return specification;
    }

    @Override
    public String describe() {
        return "Car(constructor) → " + specification;
    }
}
