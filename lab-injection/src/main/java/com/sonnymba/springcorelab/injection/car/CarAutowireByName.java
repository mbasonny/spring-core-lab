package com.sonnymba.springcorelab.injection.car;

/** autowire="byName": setSpecification(...) is matched with the bean whose id is "specification". */
public class CarAutowireByName implements Vehicle {

    private Specification specification;

    public void setSpecification(Specification specification) {
        this.specification = specification;
    }

    @Override
    public Specification getSpecification() {
        return specification;
    }

    @Override
    public String describe() {
        return "CarAutowireByName → " + specification;
    }
}
