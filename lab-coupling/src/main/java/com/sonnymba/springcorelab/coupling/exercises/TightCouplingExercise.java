package com.sonnymba.springcorelab.coupling.exercises;

import java.util.Map;

import com.sonnymba.springcorelab.core.ConfigStyle;
import com.sonnymba.springcorelab.core.ExerciseInfo;
import com.sonnymba.springcorelab.core.LabExercise;
import com.sonnymba.springcorelab.core.LabModule;
import com.sonnymba.springcorelab.core.Trace;
import com.sonnymba.springcorelab.coupling.tight.UserManager;

/** 1.1 — A class that builds its own dependency. */
public class TightCouplingExercise implements LabExercise {

    static final String SRC = "lab-coupling/src/main/java/com/sonnymba/springcorelab/coupling/";

    @Override
    public ExerciseInfo info() {
        return ExerciseInfo.builder("coupling-tight")
                .module(LabModule.COUPLING, 1)
                .title("Tight coupling")
                .concept("UserManager creates its UserDatabase with 'new'. The dependency is hidden inside the class: "
                        + "there is no seam where another implementation, or a test double, could be plugged in.")
                .takeaway("Whenever a class calls 'new' on a collaborator, it also decides how that collaborator is built. "
                        + "Changing the data source means changing — and re-testing — the manager itself.")
                .configStyle(ConfigStyle.PLAIN_JAVA)
                .sources(SRC + "tight/UserManager.java", SRC + "tight/UserDatabase.java")
                .build();
    }

    @Override
    public String execute(Map<String, String> params, Trace trace) {
        trace.info("UserManager manager = new UserManager();");
        UserManager manager = new UserManager();
        trace.inject("UserManager instantiated its own " + manager.dataSourceType().getSimpleName()
                + " (field initialiser: new UserDatabase())");
        String info = manager.getUserInfo();
        trace.output(info);
        trace.warn("No constructor parameter, no setter, no interface: the data source cannot be swapped without editing UserManager.");
        return info;
    }
}
