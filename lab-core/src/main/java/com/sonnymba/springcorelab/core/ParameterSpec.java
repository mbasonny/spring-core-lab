package com.sonnymba.springcorelab.core;

import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Describes one input of an exercise: either a closed list of choices or a short free-text value
 * restricted by {@link #TEXT_PATTERN}.
 */
public final class ParameterSpec {

    /** Letters (accents included), digits, spaces, dots, apostrophes and dashes, 1 to 40 characters. */
    public static final Pattern TEXT_PATTERN = Pattern.compile("[\\p{L}\\p{N} .'\\-]{1,40}");

    private final String name;
    private final String label;
    private final String defaultValue;
    private final List<String> choices;

    private ParameterSpec(String name, String label, String defaultValue, List<String> choices) {
        this.name = Objects.requireNonNull(name);
        this.label = Objects.requireNonNull(label);
        this.defaultValue = Objects.requireNonNull(defaultValue);
        this.choices = List.copyOf(choices);
        if (!this.choices.isEmpty() && !this.choices.contains(defaultValue)) {
            throw new IllegalArgumentException("Default value must be one of the choices for " + name);
        }
    }

    public static ParameterSpec choice(String name, String label, String defaultValue, String... choices) {
        return new ParameterSpec(name, label, defaultValue, List.of(choices));
    }

    public static ParameterSpec text(String name, String label, String defaultValue) {
        return new ParameterSpec(name, label, defaultValue, List.of());
    }

    public String getName() { return name; }
    public String getLabel() { return label; }
    public String getDefaultValue() { return defaultValue; }
    public List<String> getChoices() { return choices; }
    public boolean isChoice() { return !choices.isEmpty(); }

    /** @return an error message, or {@code null} when the value is acceptable */
    public String validate(String value) {
        if (value == null || value.isBlank()) {
            return name + " must not be blank";
        }
        if (isChoice() && !choices.contains(value)) {
            return name + " must be one of " + choices;
        }
        if (!isChoice() && !TEXT_PATTERN.matcher(value).matches()) {
            return name + " must be 1-40 letters, digits, spaces, dots, apostrophes or dashes";
        }
        return null;
    }
}
