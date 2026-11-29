package com.sonnymba.springcorelab.ioc.componentscan;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

/** Two Employee beans exist: @Qualifier tells the container which one this manager supervises. */
@Component
public class Manager {

    private final Employee employee;

    @Autowired
    public Manager(@Qualifier("employee1") Employee employee) {
        this.employee = employee;
    }

    public Employee getEmployee() {
        return employee;
    }

    @Override
    public String toString() {
        return "Manager supervising " + employee;
    }
}
