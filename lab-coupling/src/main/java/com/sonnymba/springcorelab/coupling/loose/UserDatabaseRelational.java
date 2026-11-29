package com.sonnymba.springcorelab.coupling.loose;

public class UserDatabaseRelational implements UserDataProvider {

    @Override
    public String getUserDetails() {
        return "Awa Ngono, Douala — fetched from the relational database (PostgreSQL)";
    }
}
