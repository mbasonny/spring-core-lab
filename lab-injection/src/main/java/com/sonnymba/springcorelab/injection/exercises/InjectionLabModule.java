package com.sonnymba.springcorelab.injection.exercises;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.sonnymba.springcorelab.core.LabExercise;

/** Registers the exercises of the injection module. Imported by the web application. */
@Configuration
public class InjectionLabModule {

    @Bean
    public LabExercise constructorInjectionExercise() {
        return XmlInjectionExercise.constructor();
    }

    @Bean
    public LabExercise setterInjectionExercise() {
        return XmlInjectionExercise.setter();
    }

    @Bean
    public LabExercise autowireByTypeExercise() {
        return XmlInjectionExercise.byType();
    }

    @Bean
    public LabExercise autowireByNameExercise() {
        return XmlInjectionExercise.byName();
    }

    @Bean
    public LabExercise autowireByConstructorExercise() {
        return XmlInjectionExercise.byConstructor();
    }

    @Bean
    public LabExercise qualifierExercise() {
        return new QualifierExercise();
    }

    @Bean
    public LabExercise testabilityExercise() {
        return new TestabilityExercise();
    }

    @Bean
    public LabExercise ambiguityExercise() {
        return new AmbiguityExercise();
    }
}
