package com.sonnymba.springcorelab.injection.exercises;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import com.sonnymba.springcorelab.core.ExerciseResult;
import com.sonnymba.springcorelab.core.ExerciseRunner;
import com.sonnymba.springcorelab.core.TraceStep;

class InjectionExercisesTest {

    private final ExerciseRunner runner = new ExerciseRunner();

    static Stream<Arguments> xmlExercises() {
        return Stream.of(
                Arguments.of(XmlInjectionExercise.constructor(), "Car(constructor)"),
                Arguments.of(XmlInjectionExercise.setter(), "CarSetter(setter)"),
                Arguments.of(XmlInjectionExercise.byType(), "CarAutowireByType"),
                Arguments.of(XmlInjectionExercise.byName(), "CarAutowireByName"),
                Arguments.of(XmlInjectionExercise.byConstructor(), "CarAutowireByConstructor"));
    }

    @ParameterizedTest(name = "{1}")
    @MethodSource("xmlExercises")
    @DisplayName("every XML technique injects the configured specification")
    void xmlInjection(XmlInjectionExercise exercise, String prefix) {
        ExerciseResult result = runner.run(exercise, Map.of("make", "Suzuki", "model", "Alto"));

        assertThat(result.isSuccess()).isTrue();
        assertThat(result.getOutcome()).isEqualTo(prefix + " → Suzuki Alto");
    }

    @Test
    @DisplayName("@Primary is used when no qualifier is given")
    void primary() {
        assertThat(runner.run(new QualifierExercise(), Map.of("service", "receipt")).getOutcome())
                .startsWith("[SMS sandbox → Mireille Fotso]");
    }

    @Test
    @DisplayName("@Qualifier overrides @Primary")
    void qualifier() {
        assertThat(runner.run(new QualifierExercise(), Map.of("service", "fraud-alert", "customer", "Paul Mbarga")).getOutcome())
                .startsWith("[E-mail sandbox → Paul Mbarga]");
    }

    @Test
    @DisplayName("List<Notifier> receives every implementation")
    void broadcast() {
        assertThat(runner.run(new QualifierExercise(), Map.of("service", "broadcast")).getOutcome())
                .contains("SMS sandbox").contains("E-mail sandbox");
    }

    @Test
    @DisplayName("constructor injection accepts a fake; field injection breaks outside the container")
    void testability() {
        assertThat(runner.run(new TestabilityExercise(), Map.of("style", "constructor")).getOutcome())
                .startsWith("[fake notifier captured");
        ExerciseResult field = runner.run(new TestabilityExercise(), Map.of("style", "field"));
        assertThat(field.getOutcome()).contains("NullPointerException");
        assertThat(field.getSteps()).extracting(TraceStep::getKind).contains(TraceStep.Kind.WARN);
    }

    @Test
    @DisplayName("byType with two candidates is refused at startup, byName resolves it")
    void ambiguity() {
        ExerciseResult byType = runner.run(new AmbiguityExercise(), Map.of("autowire", "byType"));
        assertThat(byType.getOutcome()).isEqualTo("Startup refused (expected): expected a single Specification but found 2: specification, busSpecification");

        ExerciseResult byName = runner.run(new AmbiguityExercise(), Map.of("autowire", "byName"));
        assertThat(byName.getOutcome()).isEqualTo("CarAutowireByName → Toyota Corolla (taxi, Douala)");
    }
}
