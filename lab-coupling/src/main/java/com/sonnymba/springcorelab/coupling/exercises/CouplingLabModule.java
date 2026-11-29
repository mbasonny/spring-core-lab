package com.sonnymba.springcorelab.coupling.exercises;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.sonnymba.springcorelab.core.LabExercise;

/** Registers the exercises of the coupling module. Imported by the web application. */
@Configuration
public class CouplingLabModule {

    @Bean
    public LabExercise tightCouplingExercise() {
        return new TightCouplingExercise();
    }

    @Bean
    public LabExercise looseCouplingExercise() {
        return new LooseCouplingExercise();
    }

    @Bean
    public LabExercise iocContainerExercise() {
        return new IocContainerExercise();
    }
}
