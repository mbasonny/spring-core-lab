package com.sonnymba.springcorelab.web.api;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import javax.validation.Valid;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sonnymba.springcorelab.core.ExerciseResult;
import com.sonnymba.springcorelab.core.ExerciseRunner;
import com.sonnymba.springcorelab.core.LabExercise;
import com.sonnymba.springcorelab.core.LabModule;
import com.sonnymba.springcorelab.web.catalog.ExerciseCatalog;
import com.sonnymba.springcorelab.web.catalog.SourceRepository;

/** REST API: browse the modules and exercises, read their sources and run them. */
@RestController
@RequestMapping(path = "/api", produces = MediaType.APPLICATION_JSON_VALUE)
public class ExerciseApiController {

    private final ExerciseCatalog catalog;
    private final ExerciseRunner runner;
    private final SourceRepository sources;

    public ExerciseApiController(ExerciseCatalog catalog, ExerciseRunner runner, SourceRepository sources) {
        this.catalog = catalog;
        this.runner = runner;
        this.sources = sources;
    }

    @GetMapping("/modules")
    public List<ModuleView> modules() {
        return Arrays.stream(LabModule.values())
                .map(m -> new ModuleView(m, catalog.byModule(m).size()))
                .collect(Collectors.toList());
    }

    @GetMapping("/exercises")
    public List<ExerciseView> exercises(@RequestParam(required = false) LabModule module) {
        List<LabExercise> selected = module == null ? catalog.all() : catalog.byModule(module);
        return selected.stream().map(e -> ExerciseView.summary(e.info())).collect(Collectors.toList());
    }

    @GetMapping("/exercises/{id}")
    public ExerciseView exercise(@PathVariable String id) {
        return ExerciseView.detail(catalog.get(id).info());
    }

    @GetMapping("/exercises/{id}/sources")
    public List<SourceFileView> sources(@PathVariable String id) {
        return catalog.get(id).info().getSourceFiles().stream()
                .map(path -> new SourceFileView(path, sources.read(path)))
                .collect(Collectors.toList());
    }

    @PostMapping(path = "/exercises/{id}/run")
    public ExerciseResult run(@PathVariable String id, @Valid @RequestBody(required = false) RunRequest request) {
        LabExercise exercise = catalog.get(id);
        return runner.run(exercise, request == null ? null : request.getParams());
    }
}
