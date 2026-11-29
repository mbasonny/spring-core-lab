package com.sonnymba.springcorelab.web.api;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.sonnymba.springcorelab.core.ExerciseInfo;
import com.sonnymba.springcorelab.core.ParameterSpec;
import com.sonnymba.springcorelab.web.catalog.ExerciseCatalog;

/** API representation of an exercise. The detailed view adds concept, takeaway and source paths. */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class ExerciseView {

    private final String id;
    private final String number;
    private final String module;
    private final String moduleLabel;
    private final String title;
    private final String configStyle;
    private final List<ParameterSpec> parameters;
    private final String concept;
    private final String takeaway;
    private final List<String> sourceFiles;

    private ExerciseView(ExerciseInfo info, boolean detailed) {
        this.id = info.getId();
        this.number = ExerciseCatalog.number(info);
        this.module = info.getModule().name();
        this.moduleLabel = info.getModule().getLabel();
        this.title = info.getTitle();
        this.configStyle = info.getConfigStyle().getLabel();
        this.parameters = info.getParameters();
        this.concept = detailed ? info.getConcept() : null;
        this.takeaway = detailed ? info.getTakeaway() : null;
        this.sourceFiles = detailed ? info.getSourceFiles() : null;
    }

    public static ExerciseView summary(ExerciseInfo info) {
        return new ExerciseView(info, false);
    }

    public static ExerciseView detail(ExerciseInfo info) {
        return new ExerciseView(info, true);
    }

    public String getId() { return id; }
    public String getNumber() { return number; }
    public String getModule() { return module; }
    public String getModuleLabel() { return moduleLabel; }
    public String getTitle() { return title; }
    public String getConfigStyle() { return configStyle; }
    public List<ParameterSpec> getParameters() { return parameters; }
    public String getConcept() { return concept; }
    public String getTakeaway() { return takeaway; }
    public List<String> getSourceFiles() { return sourceFiles; }
}
