package com.sonnymba.springcorelab.coupling.exercises;

import static com.sonnymba.springcorelab.coupling.exercises.TightCouplingExercise.SRC;

import java.util.Map;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.sonnymba.springcorelab.core.ConfigStyle;
import com.sonnymba.springcorelab.core.ExerciseInfo;
import com.sonnymba.springcorelab.core.LabContexts;
import com.sonnymba.springcorelab.core.LabExercise;
import com.sonnymba.springcorelab.core.LabModule;
import com.sonnymba.springcorelab.core.ParameterSpec;
import com.sonnymba.springcorelab.core.Trace;
import com.sonnymba.springcorelab.coupling.loose.UserManager;

/** 1.3 — Handing the wiring to the Spring container. */
public class IocContainerExercise implements LabExercise {

    static final String CONFIG = "coupling/applicationIOC.xml";

    @Override
    public ExerciseInfo info() {
        return ExerciseInfo.builder("coupling-ioc")
                .module(LabModule.COUPLING, 3)
                .title("Inversion of control")
                .concept("The same loosely coupled classes, but nobody calls 'new' any more: an XML file declares three "
                        + "providers and three managers, and the ApplicationContext builds and wires them.")
                .takeaway("Control is inverted: objects no longer look for or build their collaborators, the container "
                        + "hands them over. Changing the wiring is a configuration change, not a code change.")
                .configStyle(ConfigStyle.XML)
                .parameters(ParameterSpec.choice("bean", "Manager bean to fetch", "userManagerWithRelational",
                        "userManagerWithRelational", "userManagerWithNoSql", "userManagerWithWebService"))
                .sources("lab-coupling/src/main/resources/" + CONFIG, SRC + "loose/UserManager.java")
                .build();
    }

    @Override
    public String execute(Map<String, String> params, Trace trace) {
        try (ClassPathXmlApplicationContext context = LabContexts.xml(trace, params, CONFIG)) {
            String beanName = params.get("bean");
            trace.info("context.getBean(\"" + beanName + "\", UserManager.class)");
            UserManager manager = context.getBean(beanName, UserManager.class);
            trace.inject(beanName + " received " + manager.getUserDataProvider().getClass().getSimpleName()
                    + " through <constructor-arg ref=.../>");
            String info = manager.getUserInfo();
            trace.output(info);
            return info;
        }
    }
}
