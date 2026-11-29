package com.sonnymba.springcorelab.injection.car;

/** Setter injection: the object is created first, then the dependency is set (it may be optional or changed later). */
public class CarSetter implements Vehicle {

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
        return "CarSetter(setter) → " + specification;
    }
}
