package com.sonnymba.springcorelab.core;

/** How the beans of an exercise are declared. */
public enum ConfigStyle {
    PLAIN_JAVA("Plain Java"),
    XML("XML configuration"),
    JAVA_CONFIG("Java @Configuration"),
    ANNOTATIONS("Annotations & component scan");

    private final String label;

    ConfigStyle(String label) { this.label = label; }

    public String getLabel() { return label; }
}
