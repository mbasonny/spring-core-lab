package com.sonnymba.springcorelab.core;

/** The independent Maven modules of the lab, in reading order. */
public enum LabModule {

    COUPLING("lab-coupling", "Coupling", "Tight versus loose coupling, programming to interfaces and handing wiring to the container."),
    IOC("lab-ioc", "Inversion of Control", "How the container creates, configures, scopes and destroys beans: XML, Java config and component scanning."),
    INJECTION("lab-injection", "Dependency Injection", "Constructor and setter injection, autowiring by type, by name and by constructor, qualifiers and primary beans.");

    private final String artifactId;
    private final String label;
    private final String summary;

    LabModule(String artifactId, String label, String summary) {
        this.artifactId = artifactId;
        this.label = label;
        this.summary = summary;
    }

    public String getArtifactId() { return artifactId; }
    public String getLabel() { return label; }
    public String getSummary() { return summary; }
}
