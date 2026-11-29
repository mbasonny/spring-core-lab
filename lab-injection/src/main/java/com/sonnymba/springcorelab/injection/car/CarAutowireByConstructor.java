package com.sonnymba.springcorelab.injection.car;

/** autowire="constructor": like byType, but applied to constructor arguments. */
public class CarAutowireByConstructor implements Vehicle {

    private final Specification specification;

    public CarAutowireByConstructor(Specification specification) {
        this.specification = specification;
    }

    @Override
    public Specification getSpecification() {
        return specification;
    }

    @Override
    public String describe() {
        return "CarAutowireByConstructor → " + specification;
    }
}
