package com.sonnymba.springcorelab.coupling.loose;

/** The abstraction the manager depends on: "something that can provide user details". */
public interface UserDataProvider {

    String getUserDetails();
}
