package com.sonnymba.springcorelab.core;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Immutable metadata describing an exercise. Build it with {@link #builder(String)}. */
public final class ExerciseInfo {

    private final String id;
    private final LabModule module;
    private final int order;
    private final String title;
    private final String concept;
    private final String takeaway;
    private final ConfigStyle configStyle;
    private final List<ParameterSpec> parameters;
    private final List<String> sourceFiles;

    private ExerciseInfo(Builder b) {
        this.id = Objects.requireNonNull(b.id, "id");
        this.module = Objects.requireNonNull(b.module, "module");
        this.order = b.order;
        this.title = Objects.requireNonNull(b.title, "title");
        this.concept = Objects.requireNonNull(b.concept, "concept");
        this.takeaway = Objects.requireNonNull(b.takeaway, "takeaway");
        this.configStyle = Objects.requireNonNull(b.configStyle, "configStyle");
        this.parameters = List.copyOf(b.parameters);
        this.sourceFiles = List.copyOf(b.sourceFiles);
    }

    public static Builder builder(String id) {
        return new Builder(id);
    }

    public String getId() { return id; }
    public LabModule getModule() { return module; }
    public int getOrder() { return order; }
    public String getTitle() { return title; }
    public String getConcept() { return concept; }
    public String getTakeaway() { return takeaway; }
    public ConfigStyle getConfigStyle() { return configStyle; }
    public List<ParameterSpec> getParameters() { return parameters; }
    /** Source files of the exercise, relative to the repository root (e.g. {@code lab-ioc/src/main/java/...}). */
    public List<String> getSourceFiles() { return sourceFiles; }

    public static final class Builder {
        private final String id;
        private LabModule module;
        private int order;
        private String title;
        private String concept;
        private String takeaway;
        private ConfigStyle configStyle = ConfigStyle.PLAIN_JAVA;
        private List<ParameterSpec> parameters = Collections.emptyList();
        private List<String> sourceFiles = Collections.emptyList();

        private Builder(String id) { this.id = id; }

        public Builder module(LabModule module, int order) { this.module = module; this.order = order; return this; }
        public Builder title(String title) { this.title = title; return this; }
        public Builder concept(String concept) { this.concept = concept; return this; }
        public Builder takeaway(String takeaway) { this.takeaway = takeaway; return this; }
        public Builder configStyle(ConfigStyle style) { this.configStyle = style; return this; }
        public Builder parameters(ParameterSpec... specs) { this.parameters = List.of(specs); return this; }
        public Builder sources(String... files) { this.sourceFiles = List.of(files); return this; }
        public ExerciseInfo build() { return new ExerciseInfo(this); }
    }
}
