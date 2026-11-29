package com.sonnymba.springcorelab.coupling.tight;

/**
 * TIGHT COUPLING: the manager instantiates its own dependency.
 * <ul>
 *     <li>switching to another data source means editing this class;</li>
 *     <li>a unit test cannot replace {@link UserDatabase} with a fake.</li>
 * </ul>
 */
public class UserManager {

    private final UserDatabase userDatabase = new UserDatabase();

    public String getUserInfo() {
        return userDatabase.getUserDetails();
    }

    /** Exposed only so the lab can show which implementation is hard-wired. */
    public Class<?> dataSourceType() {
        return userDatabase.getClass();
    }
}
