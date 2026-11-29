package com.sonnymba.springcorelab.core;

import java.util.List;
import java.util.Map;

/** Outcome of one run of an exercise. */
public final class ExerciseResult {

    private final String exerciseId;
    private final boolean success;
    private final String outcome;
    private final Map<String, String> parameters;
    private final List<TraceStep> steps;
    private final long durationMillis;

    public ExerciseResult(String exerciseId, boolean success, String outcome, Map<String, String> parameters,
                          List<TraceStep> steps, long durationMillis) {
        this.exerciseId = exerciseId;
        this.success = success;
        this.outcome = outcome;
        this.parameters = Map.copyOf(parameters);
        this.steps = List.copyOf(steps);
        this.durationMillis = durationMillis;
    }

    public String getExerciseId() { return exerciseId; }
    public boolean isSuccess() { return success; }
    public String getOutcome() { return outcome; }
    public Map<String, String> getParameters() { return parameters; }
    public List<TraceStep> getSteps() { return steps; }
    public long getDurationMillis() { return durationMillis; }
}
