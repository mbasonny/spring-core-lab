package com.sonnymba.springcorelab.ioc.exercises;

import static com.sonnymba.springcorelab.ioc.exercises.IocSources.JAVA;

import java.util.Map;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.sonnymba.springcorelab.core.ConfigStyle;
import com.sonnymba.springcorelab.core.ExerciseInfo;
import com.sonnymba.springcorelab.core.LabContexts;
import com.sonnymba.springcorelab.core.LabExercise;
import com.sonnymba.springcorelab.core.LabModule;
import com.sonnymba.springcorelab.core.Trace;
import com.sonnymba.springcorelab.ioc.lifecycle.LifecycleConfig;
import com.sonnymba.springcorelab.ioc.lifecycle.PaymentGatewayClient;

/** 2.5 — The lifecycle of a bean, from constructor to destroy method. */
public class LifecycleExercise implements LabExercise {

    @Override
    public ExerciseInfo info() {
        return ExerciseInfo.builder("ioc-lifecycle")
                .module(LabModule.IOC, 5)
                .title("Bean lifecycle")
                .concept("PaymentGatewayClient (a sandbox Mobile Money client) implements every callback: @PostConstruct, "
                        + "InitializingBean, a custom initMethod and their three destruction counterparts.")
                .takeaway("Initialisation runs after injection is complete, destruction when the context closes. Prefer "
                        + "@PostConstruct/@PreDestroy or initMethod/destroyMethod over the Spring interfaces to keep classes framework-agnostic.")
                .configStyle(ConfigStyle.JAVA_CONFIG)
                .sources(JAVA + "lifecycle/PaymentGatewayClient.java", JAVA + "lifecycle/LifecycleConfig.java")
                .build();
    }

    @Override
    public String execute(Map<String, String> params, Trace trace) {
        String pong;
        try (AnnotationConfigApplicationContext context = LabContexts.annotations(trace, params, LifecycleConfig.class)) {
            pong = context.getBean(PaymentGatewayClient.class).ping();
            trace.output(pong);
            trace.container("context.close()");
        }
        return pong;
    }
}
