package com.sonnymba.springcorelab.web.catalog;

public class ExerciseNotFoundException extends RuntimeException {

    public ExerciseNotFoundException(String id) {
        super("No exercise with id '" + id + "'");
    }
}
