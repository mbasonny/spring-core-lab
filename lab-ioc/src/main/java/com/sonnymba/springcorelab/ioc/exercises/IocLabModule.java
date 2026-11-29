package com.sonnymba.springcorelab.ioc.exercises;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.sonnymba.springcorelab.core.LabExercise;

/** Registers the exercises of the IoC module. Imported by the web application. */
@Configuration
public class IocLabModule {

    @Bean
    public LabExercise xmlBeanExercise() {
        return new XmlBeanExercise();
    }

    @Bean
    public LabExercise javaConfigExercise() {
        return new JavaConfigExercise();
    }

    @Bean
    public LabExercise componentScanExercise() {
        return new ComponentScanExercise();
    }

    @Bean
    public LabExercise scopesExercise() {
        return new ScopesExercise();
    }

    @Bean
    public LabExercise lifecycleExercise() {
        return new LifecycleExercise();
    }
}
