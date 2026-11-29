package com.sonnymba.springcorelab.web.catalog;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.sonnymba.springcorelab.core.ExerciseInfo;
import com.sonnymba.springcorelab.core.LabExercise;
import com.sonnymba.springcorelab.core.LabModule;

/** Every {@link LabExercise} bean, sorted by module then by order. */
@Component
public class ExerciseCatalog {

    private final Map<String, LabExercise> exercises;

    public ExerciseCatalog(List<LabExercise> exercises) {
        this.exercises = exercises.stream()
                .sorted(Comparator.comparing((LabExercise e) -> e.info().getModule())
                        .thenComparingInt(e -> e.info().getOrder()))
                .collect(Collectors.toMap(e -> e.info().getId(), Function.identity(),
                        (a, b) -> {
                            throw new IllegalStateException("Duplicate exercise id " + a.info().getId());
                        }, LinkedHashMap::new));
    }

    public List<LabExercise> all() {
        return List.copyOf(exercises.values());
    }

    public List<LabExercise> byModule(LabModule module) {
        return exercises.values().stream().filter(e -> e.info().getModule() == module).collect(Collectors.toList());
    }

    public Optional<LabExercise> find(String id) {
        return Optional.ofNullable(exercises.get(id));
    }

    public LabExercise get(String id) {
        return find(id).orElseThrow(() -> new ExerciseNotFoundException(id));
    }

    /** Display number such as "2.3" (module position, exercise order). */
    public static String number(ExerciseInfo info) {
        return (info.getModule().ordinal() + 1) + "." + info.getOrder();
    }
}
