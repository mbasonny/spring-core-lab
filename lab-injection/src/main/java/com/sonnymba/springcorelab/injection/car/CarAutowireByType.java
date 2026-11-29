package com.sonnymba.springcorelab.injection.car;

/** autowire="byType": the container calls setSpecification with THE bean whose type is Specification. */
public class CarAutowireByType implements Vehicle {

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
        return "CarAutowireByType → " + specification;
    }
}
