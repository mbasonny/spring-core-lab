package com.sonnymba.springcorelab.coupling.loose;

public class UserDatabaseNoSql implements UserDataProvider {

    @Override
    public String getUserDetails() {
        return "Awa Ngono, Douala — fetched from the document store (MongoDB)";
    }
}
