package com.sonnymba.springcorelab.web;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.startsWith;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import com.sonnymba.springcorelab.web.api.ExerciseApiController;
import com.sonnymba.springcorelab.web.catalog.ExerciseCatalog;
import com.sonnymba.springcorelab.web.catalog.SourceRepository;

/** Web-layer tests of the REST API with MockMvc (real exercises, no HTTP server). */
@ExtendWith(SpringExtension.class)
@WebMvcTest(ExerciseApiController.class)
@Import({ExerciseCatalog.class, SourceRepository.class})
class ExerciseApiControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    @DisplayName("GET /api/modules lists the three modules with their exercise counts")
    void modules() throws Exception {
        mvc.perform(get("/api/modules"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$[0].id").value("COUPLING"))
                .andExpect(jsonPath("$[0].exerciseCount").value(3))
                .andExpect(jsonPath("$[1].exerciseCount").value(5))
                .andExpect(jsonPath("$[2].exerciseCount").value(8));
    }

    @Test
    @DisplayName("GET /api/exercises?module=IOC filters by module, in order")
    void exercisesByModule() throws Exception {
        mvc.perform(get("/api/exercises").param("module", "IOC"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(5)))
                .andExpect(jsonPath("$[0].id").value("ioc-xml-bean"))
                .andExpect(jsonPath("$[0].number").value("2.1"))
                .andExpect(jsonPath("$[0].concept").doesNotExist());
    }

    @Test
    @DisplayName("an unknown module value is a 400")
    void badModule() throws Exception {
        mvc.perform(get("/api/exercises").param("module", "SPRING_MAGIC"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Malformed request"));
    }

    @Test
    @DisplayName("GET /api/exercises/{id} returns the detailed view")
    void detail() throws Exception {
        mvc.perform(get("/api/exercises/coupling-loose"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Loose coupling by hand"))
                .andExpect(jsonPath("$.parameters[0].name").value("provider"))
                .andExpect(jsonPath("$.parameters[0].choice").value(true))
                .andExpect(jsonPath("$.sourceFiles", hasSize(4)));
    }

    @Test
    @DisplayName("unknown exercise is a 404 with a uniform error body")
    void notFound() throws Exception {
        mvc.perform(get("/api/exercises/does-not-exist"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").value("No exercise with id 'does-not-exist'"))
                .andExpect(jsonPath("$.path").value("/api/exercises/does-not-exist"));
    }

    @Test
    @DisplayName("POST run without body uses the defaults")
    void runWithDefaults() throws Exception {
        mvc.perform(post("/api/exercises/ioc-scopes/run"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.parameters.requests").value("3"))
                .andExpect(jsonPath("$.outcome").value(startsWith("singleton: 1 instance")));
    }

    @Test
    @DisplayName("POST run with parameters returns the trace")
    void runWithParameters() throws Exception {
        mvc.perform(post("/api/exercises/injection-qualifiers/run").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"params\":{\"service\":\"fraud-alert\",\"customer\":\"Yannick Tchoua\"}}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.outcome").value(startsWith("[E-mail sandbox → Yannick Tchoua]")))
                .andExpect(jsonPath("$.steps[0].kind").value("CONTAINER"));
    }

    @Test
    @DisplayName("invalid parameter values are rejected with details")
    void invalidParameters() throws Exception {
        mvc.perform(post("/api/exercises/coupling-loose/run").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"params\":{\"provider\":\"oracle\"}}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Invalid exercise parameters"))
                .andExpect(jsonPath("$.details[0]").value(containsString("provider must be one of")));
    }

    @Test
    @DisplayName("Bean Validation rejects a null params map")
    void invalidBody() throws Exception {
        mvc.perform(post("/api/exercises/coupling-loose/run").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"params\":null}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Invalid request body"));
    }

    @Test
    @DisplayName("malformed JSON is a 400")
    void malformedJson() throws Exception {
        mvc.perform(post("/api/exercises/coupling-loose/run").contentType(MediaType.APPLICATION_JSON).content("{oops"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Malformed request"));
    }

    @Test
    @DisplayName("GET sources returns the packaged module files")
    void sources() throws Exception {
        mvc.perform(get("/api/exercises/coupling-ioc/sources"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("applicationIOC.xml"))
                .andExpect(jsonPath("$[0].language").value("xml"))
                .andExpect(jsonPath("$[0].content").value(containsString("userManagerWithNoSql")))
                .andExpect(jsonPath("$[1].content").value(containsString("public class UserManager")));
    }
}
