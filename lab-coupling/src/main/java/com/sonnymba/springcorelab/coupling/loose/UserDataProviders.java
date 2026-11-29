package com.sonnymba.springcorelab.coupling.loose;

/** Manual factory used by the "loose coupling without a container" exercise. */
public final class UserDataProviders {

    public static final String RELATIONAL = "relational";
    public static final String NOSQL = "nosql";
    public static final String WEBSERVICE = "webservice";
    public static final String IN_MEMORY = "in-memory";

    private UserDataProviders() {
    }

    public static UserDataProvider create(String kind) {
        switch (kind) {
            case RELATIONAL: return new UserDatabaseRelational();
            case NOSQL: return new UserDatabaseNoSql();
            case WEBSERVICE: return new WebServiceDataProvider();
            case IN_MEMORY: return new InMemoryUserDataProvider("Test user, Montréal — served by an in-memory fake");
            default: throw new IllegalArgumentException("Unknown provider: " + kind);
        }
    }
}
