package com.sonnymba.springcorelab.coupling;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.sonnymba.springcorelab.core.ExerciseResult;
import com.sonnymba.springcorelab.core.ExerciseRunner;
import com.sonnymba.springcorelab.core.TraceStep;
import com.sonnymba.springcorelab.coupling.exercises.IocContainerExercise;
import com.sonnymba.springcorelab.coupling.exercises.LooseCouplingExercise;
import com.sonnymba.springcorelab.coupling.exercises.TightCouplingExercise;

class CouplingExercisesTest {

    private final ExerciseRunner runner = new ExerciseRunner();

    @Test
    void tightCouplingWarnsThatNothingCanBeSwapped() {
        ExerciseResult result = runner.run(new TightCouplingExercise(), Map.of());

        assertThat(result.isSuccess()).isTrue();
        assertThat(result.getSteps()).extracting(TraceStep::getKind).contains(TraceStep.Kind.WARN);
    }

    @ParameterizedTest
    @CsvSource({"relational,PostgreSQL", "nosql,MongoDB", "webservice,web service", "in-memory,in-memory fake"})
    void looseCouplingUsesTheChosenProvider(String provider, String expected) {
        ExerciseResult result = runner.run(new LooseCouplingExercise(), Map.of("provider", provider));

        assertThat(result.getOutcome()).contains(expected);
    }

    @ParameterizedTest
    @CsvSource({"userManagerWithRelational,PostgreSQL", "userManagerWithNoSql,MongoDB", "userManagerWithWebService,web service"})
    void containerWiresManagersFromXml(String bean, String expected) {
        ExerciseResult result = runner.run(new IocContainerExercise(), Map.of("bean", bean));

        assertThat(result.isSuccess()).isTrue();
        assertThat(result.getOutcome()).contains(expected);
        assertThat(result.getSteps()).extracting(TraceStep::getMessage)
                .anyMatch(m -> m.startsWith("Bean 'relationalProvider' ready"))
                .anyMatch(m -> m.startsWith("Bean '" + bean + "' ready"));
    }
}
