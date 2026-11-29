package com.sonnymba.springcorelab.ioc.exercises;

import static com.sonnymba.springcorelab.ioc.exercises.IocSources.JAVA;

import java.util.Map;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.sonnymba.springcorelab.core.ConfigStyle;
import com.sonnymba.springcorelab.core.ExerciseInfo;
import com.sonnymba.springcorelab.core.LabContexts;
import com.sonnymba.springcorelab.core.LabExercise;
import com.sonnymba.springcorelab.core.LabModule;
import com.sonnymba.springcorelab.core.ParameterSpec;
import com.sonnymba.springcorelab.core.Trace;
import com.sonnymba.springcorelab.ioc.scopes.ExchangeRateService;
import com.sonnymba.springcorelab.ioc.scopes.ScopesConfig;
import com.sonnymba.springcorelab.ioc.scopes.ShoppingCart;

/** 2.4 — Singleton versus prototype scope. */
public class ScopesExercise implements LabExercise {

    @Override
    public ExerciseInfo info() {
        return ExerciseInfo.builder("ioc-scopes")
                .module(LabModule.IOC, 4)
                .title("Bean scopes")
                .concept("ExchangeRateService is a singleton (the default); ShoppingCart is a prototype. The exercise "
                        + "requests each bean several times and compares the identities of what the container returns.")
                .takeaway("Singletons must be stateless or thread-safe because everybody shares them. Stateful, per-user "
                        + "objects need a narrower scope (prototype here, request/session in a web application).")
                .configStyle(ConfigStyle.JAVA_CONFIG)
                .parameters(ParameterSpec.choice("requests", "getBean() calls per bean", "3", "2", "3", "5"))
                .sources(JAVA + "scopes/ScopesConfig.java", JAVA + "scopes/ShoppingCart.java",
                        JAVA + "scopes/ExchangeRateService.java")
                .build();
    }

    @Override
    public String execute(Map<String, String> params, Trace trace) {
        int requests = Integer.parseInt(params.get("requests"));
        try (AnnotationConfigApplicationContext context = LabContexts.annotations(trace, params, ScopesConfig.class)) {
            ExchangeRateService firstRates = null;
            ShoppingCart firstCart = null;
            int distinctCarts = 0;
            for (int i = 1; i <= requests; i++) {
                ExchangeRateService rates = context.getBean(ExchangeRateService.class);
                ShoppingCart cart = context.getBean(ShoppingCart.class);
                trace.info("getBean #" + i + " → ExchangeRateService@" + id(rates) + ", ShoppingCart@" + id(cart));
                if (i == 1) {
                    firstRates = rates;
                    firstCart = cart;
                    distinctCarts = 1;
                } else if (cart != firstCart) {
                    distinctCarts++;
                }
                if (rates != firstRates) {
                    throw new IllegalStateException("singleton returned two instances");
                }
                if (cart.getRates() != rates) {
                    throw new IllegalStateException("prototype did not receive the shared singleton");
                }
            }
            trace.inject("Every ShoppingCart received the same singleton ExchangeRateService");
            String outcome = "singleton: 1 instance for " + requests + " requests; prototype: "
                    + distinctCarts + " instances for " + requests + " requests";
            trace.output(outcome);
            trace.output("10 000 XAF ≈ " + String.format(java.util.Locale.CANADA_FRENCH, "%.2f", firstRates.xafToCad(10_000)) + " CAD (fictional rate)");
            return outcome;
        }
    }

    private static String id(Object o) {
        return Integer.toHexString(System.identityHashCode(o));
    }
}
