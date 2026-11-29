package com.sonnymba.springcorelab.core;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Validates parameters, applies defaults, runs an exercise and packages the {@link Trace}
 * into an {@link ExerciseResult}. Exceptions thrown by the exercise are reported as a failed
 * result rather than propagated: a failing container is part of what the lab shows.
 */
public final class ExerciseRunner {

    public ExerciseResult run(LabExercise exercise, Map<String, String> requested) {
        Map<String, String> params = resolve(exercise.info(), requested == null ? Map.of() : requested);
        Trace trace = new Trace();
        long start = System.nanoTime();
        boolean success = true;
        String outcome;
        try {
            outcome = exercise.execute(params, trace);
        } catch (RuntimeException ex) {
            success = false;
            outcome = ex.getClass().getSimpleName() + ": " + ex.getMessage();
            trace.warn(outcome);
        }
        long durationMillis = (System.nanoTime() - start) / 1_000_000;
        return new ExerciseResult(exercise.info().getId(), success, outcome, params, trace.getSteps(), durationMillis);
    }

    /** Merges defaults with the requested values and validates the result. */
    Map<String, String> resolve(ExerciseInfo info, Map<String, String> requested) {
        List<String> errors = new ArrayList<>();
        Map<String, String> resolved = new LinkedHashMap<>();
        for (String key : requested.keySet()) {
            boolean known = info.getParameters().stream().anyMatch(p -> p.getName().equals(key));
            if (!known) {
                errors.add("unknown parameter '" + key + "'");
            }
        }
        for (ParameterSpec spec : info.getParameters()) {
            String value = requested.getOrDefault(spec.getName(), spec.getDefaultValue());
            String error = spec.validate(value);
            if (error != null) {
                errors.add(error);
            } else {
                resolved.put(spec.getName(), value.trim());
            }
        }
        if (!errors.isEmpty()) {
            throw new InvalidParameterException(errors);
        }
        return resolved;
    }
}
