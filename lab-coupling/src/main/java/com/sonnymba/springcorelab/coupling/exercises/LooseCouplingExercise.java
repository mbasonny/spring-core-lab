package com.sonnymba.springcorelab.coupling.exercises;

import static com.sonnymba.springcorelab.coupling.exercises.TightCouplingExercise.SRC;

import java.util.Map;

import com.sonnymba.springcorelab.core.ConfigStyle;
import com.sonnymba.springcorelab.core.ExerciseInfo;
import com.sonnymba.springcorelab.core.LabExercise;
import com.sonnymba.springcorelab.core.LabModule;
import com.sonnymba.springcorelab.core.ParameterSpec;
import com.sonnymba.springcorelab.core.Trace;
import com.sonnymba.springcorelab.coupling.loose.UserDataProvider;
import com.sonnymba.springcorelab.coupling.loose.UserDataProviders;
import com.sonnymba.springcorelab.coupling.loose.UserManager;

/** 1.2 — Programming to an interface, wiring by hand. */
public class LooseCouplingExercise implements LabExercise {

    @Override
    public ExerciseInfo info() {
        return ExerciseInfo.builder("coupling-loose")
                .module(LabModule.COUPLING, 2)
                .title("Loose coupling by hand")
                .concept("UserManager now depends on the UserDataProvider interface and receives an implementation through "
                        + "its constructor. The calling code chooses the implementation — still with 'new', but outside the manager.")
                .takeaway("Depend on abstractions and accept them through the constructor: the same UserManager works with "
                        + "a relational database, a document store, a web service or an in-memory fake for tests.")
                .configStyle(ConfigStyle.PLAIN_JAVA)
                .parameters(ParameterSpec.choice("provider", "Data provider", UserDataProviders.RELATIONAL,
                        UserDataProviders.RELATIONAL, UserDataProviders.NOSQL, UserDataProviders.WEBSERVICE,
                        UserDataProviders.IN_MEMORY))
                .sources(SRC + "loose/UserManager.java", SRC + "loose/UserDataProvider.java",
                        SRC + "loose/UserDataProviders.java", SRC + "loose/InMemoryUserDataProvider.java")
                .build();
    }

    @Override
    public String execute(Map<String, String> params, Trace trace) {
        UserDataProvider provider = UserDataProviders.create(params.get("provider"));
        trace.info("UserDataProvider provider = new " + provider.getClass().getSimpleName() + "(...);");
        UserManager manager = new UserManager(provider);
        trace.inject("new UserManager(provider) — dependency passed through the constructor");
        String info = manager.getUserInfo();
        trace.output(info);
        trace.info("Wiring still lives in calling code. Next step: let the container do it (exercise 1.3).");
        return info;
    }
}
