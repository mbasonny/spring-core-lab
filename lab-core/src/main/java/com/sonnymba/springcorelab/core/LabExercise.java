package com.sonnymba.springcorelab.core;

import java.util.Map;

/**
 * Contract implemented by every exercise of the lab.
 * <p>
 * An exercise is a small, self-contained scenario that demonstrates one mechanism of the
 * Spring container. Running it must be side-effect free: each run builds (and closes) its own
 * {@link org.springframework.context.ApplicationContext} and records what happens in a {@link Trace}.
 */
public interface LabExercise {

    /** Static description of the exercise (id, module, concept, parameters, source files). */
    ExerciseInfo info();

    /**
     * Runs the exercise with already validated parameters.
     *
     * @param params parameter values keyed by {@link ParameterSpec#getName()}; missing values fall back to defaults
     * @param trace  collector receiving every step of the run
     * @return a short, human readable outcome
     */
    String execute(Map<String, String> params, Trace trace);
}
