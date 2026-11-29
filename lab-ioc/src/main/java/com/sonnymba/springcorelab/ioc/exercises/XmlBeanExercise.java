package com.sonnymba.springcorelab.ioc.exercises;

import static com.sonnymba.springcorelab.ioc.exercises.IocSources.JAVA;
import static com.sonnymba.springcorelab.ioc.exercises.IocSources.RES;

import java.util.Map;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.sonnymba.springcorelab.core.ConfigStyle;
import com.sonnymba.springcorelab.core.ExerciseInfo;
import com.sonnymba.springcorelab.core.LabContexts;
import com.sonnymba.springcorelab.core.LabExercise;
import com.sonnymba.springcorelab.core.LabModule;
import com.sonnymba.springcorelab.core.ParameterSpec;
import com.sonnymba.springcorelab.core.Trace;
import com.sonnymba.springcorelab.ioc.xml.Greeting;

/** 2.1 — Declaring a first bean in XML. */
public class XmlBeanExercise implements LabExercise {

    @Override
    public ExerciseInfo info() {
        return ExerciseInfo.builder("ioc-xml-bean")
                .module(LabModule.IOC, 1)
                .title("A first bean in XML")
                .concept("Greeting is a plain JavaBean. The XML file tells the container which class to instantiate, "
                        + "under which id, and which values to pass to its setters (resolved from ${...} placeholders).")
                .takeaway("The container owns object creation: application code asks for a bean by id instead of calling 'new'. "
                        + "Configuration values are externalised, so the same class can be configured differently per environment.")
                .configStyle(ConfigStyle.XML)
                .parameters(ParameterSpec.text("message", "Message", "Bienvenue au Spring Core Lab"),
                        ParameterSpec.text("city", "City", "Montréal"))
                .sources(RES + "ioc/applicationBeanContext.xml", JAVA + "xml/Greeting.java")
                .build();
    }

    @Override
    public String execute(Map<String, String> params, Trace trace) {
        try (ClassPathXmlApplicationContext context = LabContexts.xml(trace, params, "ioc/applicationBeanContext.xml")) {
            trace.info("Application bean definitions: " + java.util.Arrays.stream(context.getBeanDefinitionNames())
                    .filter(name -> !name.startsWith("org.springframework"))
                    .collect(java.util.stream.Collectors.joining(", ")));
            Greeting greeting = context.getBean("greeting", Greeting.class);
            trace.inject("setMessage(\"" + params.get("message") + "\") and setCity(\"" + params.get("city") + "\") called by the container");
            trace.output(greeting.toString());
            return greeting.render();
        }
    }
}
