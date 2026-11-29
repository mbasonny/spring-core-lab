package com.sonnymba.springcorelab.web;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import com.sonnymba.springcorelab.web.catalog.ExerciseCatalog;
import com.sonnymba.springcorelab.web.page.PageController;

@ExtendWith(SpringExtension.class)
@WebMvcTest(PageController.class)
@Import(ExerciseCatalog.class)
class PageControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void landingPageRendersModulesAndCallToAction() throws Exception {
        mvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("landing"))
                .andExpect(model().attribute("exerciseCount", 16))
                .andExpect(content().string(containsString("Watch the Spring container")))
                .andExpect(content().string(containsString("Autowiring by name")))
                .andExpect(content().string(containsString("href=\"/lab\"")));
    }

    @Test
    void labPageSelectsRequestedExercise() throws Exception {
        mvc.perform(get("/lab").param("exercise", "ioc-lifecycle"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("selected", "ioc-lifecycle"));
    }

    @Test
    void labPageFallsBackToFirstExercise() throws Exception {
        mvc.perform(get("/lab").param("exercise", "nope"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("selected", "coupling-tight"));
    }
}
