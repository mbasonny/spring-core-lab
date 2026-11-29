package com.sonnymba.springcorelab.injection.exercises;

import static com.sonnymba.springcorelab.injection.exercises.XmlInjectionExercise.JAVA;
import static com.sonnymba.springcorelab.injection.exercises.XmlInjectionExercise.RES;

import java.util.Map;

import org.springframework.beans.factory.NoUniqueBeanDefinitionException;
import org.springframework.beans.factory.UnsatisfiedDependencyException;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.sonnymba.springcorelab.core.ConfigStyle;
import com.sonnymba.springcorelab.core.ExerciseInfo;
import com.sonnymba.springcorelab.core.LabContexts;
import com.sonnymba.springcorelab.core.LabExercise;
import com.sonnymba.springcorelab.core.LabModule;
import com.sonnymba.springcorelab.core.ParameterSpec;
import com.sonnymba.springcorelab.core.Trace;
import com.sonnymba.springcorelab.injection.car.Vehicle;

/** 3.8 — What happens when autowiring by type finds two candidates. */
public class AmbiguityExercise implements LabExercise {

    @Override
    public ExerciseInfo info() {
        return ExerciseInfo.builder("injection-ambiguity")
                .module(LabModule.INJECTION, 8)
                .title("Ambiguous autowiring")
                .concept("Two Specification beans are declared: a Douala taxi and a Montréal bus. Autowiring by type cannot choose and "
                        + "the context fails fast at startup; autowiring by name resolves the same configuration.")
                .takeaway("Spring fails at startup, not at runtime, when wiring is ambiguous — a feature. Fix it with byName, "
                        + "@Qualifier or @Primary rather than by removing beans.")
                .configStyle(ConfigStyle.XML)
                .parameters(ParameterSpec.choice("autowire", "Autowire mode", "byType", "byType", "byName"))
                .sources(RES + "injection/ambiguityByType.xml", RES + "injection/ambiguityByName.xml",
                        JAVA + "car/CarAutowireByType.java")
                .build();
    }

    @Override
    public String execute(Map<String, String> params, Trace trace) {
        String xml = "byName".equals(params.get("autowire")) ? "injection/ambiguityByName.xml" : "injection/ambiguityByType.xml";
        try (ClassPathXmlApplicationContext context = LabContexts.xml(trace, params, xml)) {
            Vehicle car = context.getBean("car", Vehicle.class);
            trace.inject("byName matched property 'specification' with bean 'specification' and ignored 'busSpecification'");
            trace.output(car.describe());
            return car.describe();
        } catch (UnsatisfiedDependencyException ex) {
            Throwable cause = ex.getMostSpecificCause();
            String reason = cause instanceof NoUniqueBeanDefinitionException
                    ? "expected a single Specification but found " + ((NoUniqueBeanDefinitionException) cause).getNumberOfBeansFound()
                    + ": " + String.join(", ", ((NoUniqueBeanDefinitionException) cause).getBeanNamesFound())
                    : cause.getMessage();
            trace.warn("Context refresh failed: " + cause.getClass().getSimpleName() + " — " + reason);
            return "Startup refused (expected): " + reason;
        }
    }
}
