package com.sonnymba.springcorelab.core;

import java.util.List;

/** Thrown when exercise parameters do not match their {@link ParameterSpec}. */
public class InvalidParameterException extends RuntimeException {

    private final List<String> errors;

    public InvalidParameterException(List<String> errors) {
        super("Invalid exercise parameters: " + String.join("; ", errors));
        this.errors = List.copyOf(errors);
    }

    public List<String> getErrors() {
        return errors;
    }
}
