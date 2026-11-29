package com.sonnymba.springcorelab.coupling.loose;

/** A hand-written fake: exactly what a unit test would plug in. */
public class InMemoryUserDataProvider implements UserDataProvider {

    private final String details;

    public InMemoryUserDataProvider(String details) {
        this.details = details;
    }

    @Override
    public String getUserDetails() {
        return details;
    }
}
