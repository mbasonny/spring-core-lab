package com.sonnymba.springcorelab.coupling.loose;

import java.util.Objects;

/**
 * LOOSE COUPLING: the manager depends on the {@link UserDataProvider} interface and receives the
 * implementation through its constructor. Whoever builds the manager decides where data comes
 * from: plain Java code, a test, or the Spring container.
 */
public class UserManager {

    private final UserDataProvider userDataProvider;

    public UserManager(UserDataProvider userDataProvider) {
        this.userDataProvider = Objects.requireNonNull(userDataProvider, "userDataProvider");
    }

    public String getUserInfo() {
        return userDataProvider.getUserDetails();
    }

    public UserDataProvider getUserDataProvider() {
        return userDataProvider;
    }
}
