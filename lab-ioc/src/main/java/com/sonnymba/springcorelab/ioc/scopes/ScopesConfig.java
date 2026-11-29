package com.sonnymba.springcorelab.ioc.scopes;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class ScopesConfig {

    /** Default scope: one shared instance per container. */
    @Bean
    public ExchangeRateService exchangeRateService() {
        return new ExchangeRateService();
    }

    /** A new instance every time it is requested. */
    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    public ShoppingCart shoppingCart(ExchangeRateService exchangeRateService) {
        return new ShoppingCart(exchangeRateService);
    }
}
