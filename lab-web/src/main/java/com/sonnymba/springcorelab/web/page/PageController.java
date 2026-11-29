package com.sonnymba.springcorelab.web.page;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

import com.sonnymba.springcorelab.core.LabExercise;
import com.sonnymba.springcorelab.core.LabModule;
import com.sonnymba.springcorelab.web.catalog.ExerciseCatalog;

/** Server-rendered pages: the public landing page and the interactive lab. */
@Controller
public class PageController {

    private final ExerciseCatalog catalog;

    private final String githubUrl;

    public PageController(ExerciseCatalog catalog, @Value("${lab.github-url}") String githubUrl) {
        this.catalog = catalog;
        this.githubUrl = githubUrl;
    }

    @ModelAttribute("githubUrl")
    public String githubUrl() {
        return githubUrl;
    }

    @GetMapping("/")
    public String landing(Model model) {
        model.addAttribute("modules", grouped());
        model.addAttribute("exerciseCount", catalog.all().size());
        return "landing";
    }

    @GetMapping("/lab")
    public String lab(@RequestParam(name = "exercise", required = false) String exerciseId, Model model) {
        List<LabExercise> all = catalog.all();
        String selected = exerciseId != null && catalog.find(exerciseId).isPresent() ? exerciseId : all.get(0).info().getId();
        model.addAttribute("modules", grouped());
        model.addAttribute("selected", selected);
        return "lab";
    }

    private Map<LabModule, List<LabExercise>> grouped() {
        Map<LabModule, List<LabExercise>> grouped = new LinkedHashMap<>();
        Arrays.stream(LabModule.values()).forEach(m -> grouped.put(m, catalog.byModule(m)));
        return grouped;
    }
}
