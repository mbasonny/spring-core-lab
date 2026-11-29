package com.sonnymba.springcorelab.injection.exercises;

import java.util.Map;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.sonnymba.springcorelab.core.ConfigStyle;
import com.sonnymba.springcorelab.core.ExerciseInfo;
import com.sonnymba.springcorelab.core.LabContexts;
import com.sonnymba.springcorelab.core.LabExercise;
import com.sonnymba.springcorelab.core.LabModule;
import com.sonnymba.springcorelab.core.ParameterSpec;
import com.sonnymba.springcorelab.core.Trace;
import com.sonnymba.springcorelab.injection.car.Vehicle;

/**
 * One exercise per XML injection technique. They share the same structure — a Specification
 * bean and a "car" bean — and differ only by how the car receives its specification.
 */
public class XmlInjectionExercise implements LabExercise {

    static final String JAVA = "lab-injection/src/main/java/com/sonnymba/springcorelab/injection/";
    static final String RES = "lab-injection/src/main/resources/";

    private final ExerciseInfo info;
    private final String xml;
    private final String mechanism;

    XmlInjectionExercise(String id, int order, String title, String xml, String carClass,
                         String mechanism, String concept, String takeaway) {
        this.xml = "injection/" + xml;
        this.mechanism = mechanism;
        this.info = ExerciseInfo.builder(id)
                .module(LabModule.INJECTION, order)
                .title(title)
                .concept(concept)
                .takeaway(takeaway)
                .configStyle(ConfigStyle.XML)
                .parameters(ParameterSpec.text("make", "Make", "Toyota"), ParameterSpec.text("model", "Model", "Corolla"))
                .sources(RES + this.xml, JAVA + "car/" + carClass + ".java", JAVA + "car/Specification.java")
                .build();
    }

    static XmlInjectionExercise constructor() {
        return new XmlInjectionExercise("injection-constructor", 1, "Constructor injection", "constructorInjection.xml", "Car",
                "<constructor-arg ref=\"specification\"/>",
                "Car declares its dependency in its only constructor. The XML passes the Specification bean with <constructor-arg ref=.../>.",
                "Constructor injection makes dependencies explicit and mandatory, allows final fields, and lets a test build the "
                        + "object with plain 'new' — the recommended default.");
    }

    static XmlInjectionExercise setter() {
        return new XmlInjectionExercise("injection-setter", 2, "Setter injection", "setterInjection.xml", "CarSetter",
                "<property name=\"specification\" ref=\"specification\"/>",
                "CarSetter is created with its no-arg constructor, then the container calls setSpecification(...) as declared by <property/>.",
                "Setter injection suits optional or re-configurable dependencies, but an object can exist in a half-initialised "
                        + "state. Use it deliberately, not by habit.");
    }

    static XmlInjectionExercise byType() {
        return new XmlInjectionExercise("injection-autowire-type", 3, "Autowiring by type", "autowireByType.xml", "CarAutowireByType",
                "autowire=\"byType\" → setSpecification(Specification)",
                "No ref at all: autowire=\"byType\" makes the container look for the single bean assignable to each setter's parameter type.",
                "Autowiring by type removes explicit wiring as long as exactly one candidate exists. With two candidates the "
                        + "context fails to start (see exercise 3.8).");
    }

    static XmlInjectionExercise byName() {
        return new XmlInjectionExercise("injection-autowire-name", 4, "Autowiring by name", "autowireByName.xml", "CarAutowireByName",
                "autowire=\"byName\" → property 'specification' = bean 'specification'",
                "autowire=\"byName\" matches each setter with the bean whose id equals the property name: setSpecification → 'specification'.",
                "Matching by name is explicit but fragile: renaming a bean or a property silently breaks the wiring.");
    }

    static XmlInjectionExercise byConstructor() {
        return new XmlInjectionExercise("injection-autowire-constructor", 5, "Autowiring by constructor", "autowireByConstructor.xml",
                "CarAutowireByConstructor", "autowire=\"constructor\" → new CarAutowireByConstructor(Specification)",
                "autowire=\"constructor\" resolves each constructor argument by type — the XML ancestor of today's implicit constructor injection.",
                "This is what modern Spring does by default for a class with a single constructor: no annotation needed.");
    }

    @Override
    public ExerciseInfo info() {
        return info;
    }

    @Override
    public String execute(Map<String, String> params, Trace trace) {
        try (ClassPathXmlApplicationContext context = LabContexts.xml(trace, params, xml)) {
            Vehicle car = context.getBean("car", Vehicle.class);
            trace.inject(mechanism);
            trace.inject(car.getClass().getSimpleName() + " received Specification[" + car.getSpecification() + "]");
            String description = car.describe();
            trace.output(description);
            return description;
        }
    }
}
