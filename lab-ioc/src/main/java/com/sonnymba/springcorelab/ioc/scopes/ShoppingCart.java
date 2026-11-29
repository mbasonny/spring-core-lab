package com.sonnymba.springcorelab.ioc.scopes;

import java.util.ArrayList;
import java.util.List;

/** Holds per-customer state: must not be shared, so it is declared with the prototype scope. */
public class ShoppingCart {

    private final ExchangeRateService rates;
    private final List<String> items = new ArrayList<>();

    public ShoppingCart(ExchangeRateService rates) {
        this.rates = rates;
    }

    public void add(String item) {
        items.add(item);
    }

    public List<String> getItems() {
        return items;
    }

    public ExchangeRateService getRates() {
        return rates;
    }
}
