package com.sonnymba.springcorelab.ioc;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import com.sonnymba.springcorelab.core.ExerciseResult;
import com.sonnymba.springcorelab.core.ExerciseRunner;
import com.sonnymba.springcorelab.core.TraceStep;
import com.sonnymba.springcorelab.ioc.exercises.ComponentScanExercise;
import com.sonnymba.springcorelab.ioc.exercises.JavaConfigExercise;
import com.sonnymba.springcorelab.ioc.exercises.LifecycleExercise;
import com.sonnymba.springcorelab.ioc.exercises.ScopesExercise;
import com.sonnymba.springcorelab.ioc.exercises.XmlBeanExercise;

class IocExercisesTest {

    private final ExerciseRunner runner = new ExerciseRunner();

    @Test
    @DisplayName("XML placeholders are resolved from the exercise parameters")
    void xmlBeanUsesParameters() {
        ExerciseResult result = runner.run(new XmlBeanExercise(), Map.of("message", "Akwaba", "city", "Bafoussam"));

        assertThat(result.isSuccess()).isTrue();
        assertThat(result.getOutcome()).isEqualTo("Akwaba — Bafoussam");
    }

    @Test
    @DisplayName("XML placeholders fall back to their defaults")
    void xmlBeanDefaults() {
        assertThat(runner.run(new XmlBeanExercise(), Map.of()).getOutcome())
                .isEqualTo("Bienvenue au Spring Core Lab — Montréal");
    }

    @Test
    @DisplayName("a @Bean factory method can choose the implementation")
    void javaConfigSelectsFormatter() {
        assertThat(runner.run(new JavaConfigExercise(), Map.of("tone", "friendly", "recipient", "Koffi")).getOutcome())
                .startsWith("Salut Koffi");
        assertThat(runner.run(new JavaConfigExercise(), Map.of("tone", "formal", "recipient", "Koffi")).getOutcome())
                .startsWith("Bonjour Koffi");
    }

    @ParameterizedTest
    @ValueSource(strings = {"annotations", "xml"})
    @DisplayName("component scan gives the same container from annotations or XML")
    void componentScan(String bootstrap) {
        ExerciseResult result = runner.run(new ComponentScanExercise(), Map.of("bootstrap", bootstrap));

        assertThat(result.isSuccess()).isTrue();
        assertThat(result.getOutcome()).isEqualTo("Manager supervising Awa Ngono (5400000 XAF/year)");
        assertThat(result.getSteps()).extracting(TraceStep::getMessage)
                .anyMatch(m -> m.contains("among 2 Employee candidates"));
    }

    @Test
    @DisplayName("singleton is shared, prototype is new on every request")
    void scopes() {
        assertThat(runner.run(new ScopesExercise(), Map.of("requests", "5")).getOutcome())
                .isEqualTo("singleton: 1 instance for 5 requests; prototype: 5 instances for 5 requests");
    }

    @Test
    @DisplayName("lifecycle callbacks run in the documented order, destruction included")
    void lifecycleOrder() {
        ExerciseResult result = runner.run(new LifecycleExercise(), Map.of());

        assertThat(result.getSteps()).filteredOn(s -> s.getKind() == TraceStep.Kind.LIFECYCLE)
                .extracting(s -> s.getMessage().substring(0, 2))
                .containsExactly("1.", "2.", "3.", "4.", "5.", "6.", "7.", "8.");
    }
}
