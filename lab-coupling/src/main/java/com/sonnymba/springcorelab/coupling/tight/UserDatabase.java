package com.sonnymba.springcorelab.coupling.tight;

/** A concrete data source. Nothing abstracts it: callers depend on this exact class. */
public class UserDatabase {

    public String getUserDetails() {
        // Imagine JDBC code reaching a real database here.
        return "Awa Ngono, Douala — read directly from the MySQL users table";
    }
}
