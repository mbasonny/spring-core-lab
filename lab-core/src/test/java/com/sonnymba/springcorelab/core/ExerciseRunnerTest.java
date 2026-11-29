package com.sonnymba.springcorelab.core;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ExerciseRunnerTest {

    private final ExerciseRunner runner = new ExerciseRunner();

    private final LabExercise echo = new LabExercise() {
        @Override
        public ExerciseInfo info() {
            return ExerciseInfo.builder("test.echo").module(LabModule.COUPLING, 1).title("Echo")
                    .concept("c").takeaway("t")
                    .parameters(ParameterSpec.choice("mode", "Mode", "ok", "ok", "boom"),
                            ParameterSpec.text("name", "Name", "Awa"))
                    .build();
        }

        @Override
        public String execute(Map<String, String> params, Trace trace) {
            if ("boom".equals(params.get("mode"))) {
                throw new IllegalStateException("container failed");
            }
            trace.output("Hello " + params.get("name"));
            return "done";
        }
    };

    @Test
    @DisplayName("defaults are applied when no parameter is given")
    void appliesDefaults() {
        ExerciseResult result = runner.run(echo, null);

        assertThat(result.isSuccess()).isTrue();
        assertThat(result.getParameters()).containsEntry("mode", "ok").containsEntry("name", "Awa");
        assertThat(result.getSteps()).extracting(TraceStep::getMessage).containsExactly("Hello Awa");
    }

    @Test
    @DisplayName("an exception thrown by the exercise becomes a failed result with a WARN step")
    void reportsFailure() {
        ExerciseResult result = runner.run(echo, Map.of("mode", "boom"));

        assertThat(result.isSuccess()).isFalse();
        assertThat(result.getOutcome()).isEqualTo("IllegalStateException: container failed");
        assertThat(result.getSteps()).last().extracting(TraceStep::getKind).isEqualTo(TraceStep.Kind.WARN);
    }

    @Test
    @DisplayName("invalid choice, invalid text and unknown keys are all reported")
    void rejectsInvalidParameters() {
        assertThatThrownBy(() -> runner.run(echo, Map.of("mode", "maybe", "name", "<script>", "extra", "x")))
                .isInstanceOf(InvalidParameterException.class)
                .satisfies(ex -> assertThat(((InvalidParameterException) ex).getErrors()).hasSize(3));
    }

    @Test
    @DisplayName("accented names are accepted as free text")
    void acceptsAccents() {
        assertThat(runner.run(echo, Map.of("name", "Hélène Côté")).getParameters()).containsEntry("name", "Hélène Côté");
    }
}
