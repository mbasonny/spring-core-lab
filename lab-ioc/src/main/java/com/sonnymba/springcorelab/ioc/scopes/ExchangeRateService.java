package com.sonnymba.springcorelab.ioc.scopes;

/** Stateless and expensive to build: a natural singleton. Rates are fictional. */
public class ExchangeRateService {

    public double xafToCad(long amountXaf) {
        return amountXaf * 0.0022;
    }
}
