package com.sonnymba.springcorelab.web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;

import com.sonnymba.springcorelab.core.ExerciseRunner;
import com.sonnymba.springcorelab.coupling.exercises.CouplingLabModule;
import com.sonnymba.springcorelab.injection.exercises.InjectionLabModule;
import com.sonnymba.springcorelab.ioc.exercises.IocLabModule;

/**
 * Web front of the lab. Component scanning is limited to this package on purpose: the exercise
 * modules contain {@code @Component} classes that must only live in the isolated contexts the
 * exercises create, so each module is imported explicitly through its {@code *LabModule} class.
 */
@SpringBootApplication
@Import({CouplingLabModule.class, IocLabModule.class, InjectionLabModule.class})
public class SpringCoreLabApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringCoreLabApplication.class, args);
    }

    @Bean
    public ExerciseRunner exerciseRunner() {
        return new ExerciseRunner();
    }
}
