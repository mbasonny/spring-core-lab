package com.sonnymba.springcorelab.web.catalog;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.sonnymba.springcorelab.core.ExerciseInfo;
import com.sonnymba.springcorelab.core.LabExercise;
import com.sonnymba.springcorelab.core.LabModule;

class ExerciseCatalogTest {

    private static LabExercise exercise(String id, LabModule module, int order) {
        LabExercise exercise = mock(LabExercise.class);
        given(exercise.info()).willReturn(ExerciseInfo.builder(id).module(module, order).title(id)
                .concept("c").takeaway("t").build());
        return exercise;
    }

    @Test
    void sortsByModuleThenOrder() {
        ExerciseCatalog catalog = new ExerciseCatalog(List.of(
                exercise("b", LabModule.INJECTION, 1), exercise("c", LabModule.COUPLING, 2), exercise("a", LabModule.COUPLING, 1)));

        assertThat(catalog.all()).extracting(e -> e.info().getId()).containsExactly("a", "c", "b");
        assertThat(catalog.byModule(LabModule.COUPLING)).hasSize(2);
        assertThat(ExerciseCatalog.number(catalog.get("b").info())).isEqualTo("3.1");
    }

    @Test
    void rejectsDuplicateIds() {
        assertThatThrownBy(() -> new ExerciseCatalog(List.of(
                exercise("x", LabModule.IOC, 1), exercise("x", LabModule.IOC, 2))))
                .isInstanceOf(IllegalStateException.class).hasMessageContaining("Duplicate exercise id x");
    }

    @Test
    void unknownIdThrows() {
        assertThatThrownBy(() -> new ExerciseCatalog(List.of()).get("nope")).isInstanceOf(ExerciseNotFoundException.class);
    }
}
