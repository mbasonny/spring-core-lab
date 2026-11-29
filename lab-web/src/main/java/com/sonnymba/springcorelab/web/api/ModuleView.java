package com.sonnymba.springcorelab.web.api;

import com.sonnymba.springcorelab.core.LabModule;

/** A lab module as exposed by the API. */
public final class ModuleView {

    private final String id;
    private final String artifactId;
    private final String label;
    private final String summary;
    private final int exerciseCount;

    public ModuleView(LabModule module, int exerciseCount) {
        this.id = module.name();
        this.artifactId = module.getArtifactId();
        this.label = module.getLabel();
        this.summary = module.getSummary();
        this.exerciseCount = exerciseCount;
    }

    public String getId() { return id; }
    public String getArtifactId() { return artifactId; }
    public String getLabel() { return label; }
    public String getSummary() { return summary; }
    public int getExerciseCount() { return exerciseCount; }
}
