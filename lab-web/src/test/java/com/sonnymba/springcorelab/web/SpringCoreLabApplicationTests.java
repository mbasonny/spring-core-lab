package com.sonnymba.springcorelab.web;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import com.sonnymba.springcorelab.core.LabExercise;
import com.sonnymba.springcorelab.web.catalog.ExerciseCatalog;

/** Full application on a random port: every exercise must run successfully through HTTP. */
@ExtendWith(SpringExtension.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class SpringCoreLabApplicationTests {

    @Autowired
    private TestRestTemplate http;

    @Autowired
    private ExerciseCatalog catalog;

    @Test
    void everyExerciseRunsWithItsDefaults() {
        List<LabExercise> all = catalog.all();
        assertThat(all).hasSize(16);
        for (LabExercise exercise : all) {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            ResponseEntity<Map> response = http.postForEntity("/api/exercises/" + exercise.info().getId() + "/run",
                    new HttpEntity<>("{\"params\":{}}", headers), Map.class);
            assertThat(response.getStatusCode()).as(exercise.info().getId()).isEqualTo(HttpStatus.OK);
            assertThat(response.getBody()).as(exercise.info().getId()).containsEntry("success", true);
        }
    }

    @Test
    void healthEndpointIsUp() {
        ResponseEntity<Map> health = http.getForEntity("/actuator/health", Map.class);
        assertThat(health.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(health.getBody()).containsEntry("status", "UP");
    }

    @Test
    void staticAssetsAreServed() {
        assertThat(http.getForEntity("/css/app.css", String.class).getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(http.getForEntity("/js/lab.js", String.class).getStatusCode()).isEqualTo(HttpStatus.OK);
    }
}
