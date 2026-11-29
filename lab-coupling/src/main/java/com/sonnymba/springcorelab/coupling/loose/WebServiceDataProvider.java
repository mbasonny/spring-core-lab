package com.sonnymba.springcorelab.coupling.loose;

public class WebServiceDataProvider implements UserDataProvider {

    @Override
    public String getUserDetails() {
        return "Awa Ngono, Douala — fetched from the partner REST web service (sandbox)";
    }
}
