package com.sonnymba.springcorelab.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Ordered log of what happens during a run. It replaces {@code System.out.println} so that
 * the web UI and the tests can both observe the container at work.
 * <p>
 * Not thread-safe on purpose: one instance per run.
 */
public final class Trace {

    private final List<TraceStep> steps = new ArrayList<>();

    public Trace info(String message) { return add(TraceStep.Kind.INFO, message); }
    public Trace container(String message) { return add(TraceStep.Kind.CONTAINER, message); }
    public Trace inject(String message) { return add(TraceStep.Kind.INJECT, message); }
    public Trace lifecycle(String message) { return add(TraceStep.Kind.LIFECYCLE, message); }
    public Trace output(String message) { return add(TraceStep.Kind.OUTPUT, message); }
    public Trace warn(String message) { return add(TraceStep.Kind.WARN, message); }

    private Trace add(TraceStep.Kind kind, String message) {
        steps.add(new TraceStep(steps.size() + 1, kind, message));
        return this;
    }

    public List<TraceStep> getSteps() {
        return Collections.unmodifiableList(steps);
    }

    /** Convenience for assertions: the messages of a given kind, in order. */
    public List<String> messages(TraceStep.Kind kind) {
        List<String> result = new ArrayList<>();
        for (TraceStep step : steps) {
            if (step.getKind() == kind) {
                result.add(step.getMessage());
            }
        }
        return result;
    }
}
