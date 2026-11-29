package com.sonnymba.springcorelab.core;

/** One line of a {@link Trace}. */
public final class TraceStep {

    public enum Kind { INFO, CONTAINER, INJECT, LIFECYCLE, OUTPUT, WARN }

    private final int index;
    private final Kind kind;
    private final String message;

    public TraceStep(int index, Kind kind, String message) {
        this.index = index;
        this.kind = kind;
        this.message = message;
    }

    public int getIndex() { return index; }
    public Kind getKind() { return kind; }
    public String getMessage() { return message; }

    @Override
    public String toString() {
        return index + ". [" + kind + "] " + message;
    }
}
