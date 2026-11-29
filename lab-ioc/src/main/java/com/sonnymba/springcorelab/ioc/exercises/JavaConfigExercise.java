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
import com.sonnymba.springcorelab.ioc.javaconfig.WelcomeConfig;
import com.sonnymba.springcorelab.ioc.javaconfig.WelcomeService;

/** 2.2 — Configuration by class: {@code @Configuration} and {@code @Bean}. */
public class JavaConfigExercise implements LabExercise {

    @Override
    public ExerciseInfo info() {
        return ExerciseInfo.builder("ioc-java-config")
                .module(LabModule.IOC, 2)
                .title("Configuration by class")
                .concept("WelcomeConfig replaces the XML file: each @Bean method is a factory the container calls. "
                        + "welcomeService(...) declares its dependency as a method parameter, and the container resolves it.")
                .takeaway("Java config is type-safe and refactoring-friendly, and a factory method may contain logic: "
                        + "here the 'tone' property selects which MessageFormatter implementation is created.")
                .configStyle(ConfigStyle.JAVA_CONFIG)
                .parameters(ParameterSpec.choice("tone", "Tone", "formal", "formal", "friendly"),
                        ParameterSpec.text("recipient", "Recipient", "Hélène"))
                .sources(JAVA + "javaconfig/WelcomeConfig.java", JAVA + "javaconfig/WelcomeService.java",
                        JAVA + "javaconfig/MessageFormatter.java", JAVA + "javaconfig/FriendlyFormatter.java")
                .build();
    }

    @Override
    public String execute(Map<String, String> params, Trace trace) {
        try (AnnotationConfigApplicationContext context = LabContexts.annotations(trace, params, WelcomeConfig.class)) {
            WelcomeService service = context.getBean(WelcomeService.class);
            trace.inject("welcomeService(MessageFormatter) received " + service.getFormatter().getClass().getSimpleName());
            String message = service.welcome(params.get("recipient"));
            trace.output(message);
            return message;
        }
    }
}
