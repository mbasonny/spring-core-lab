package com.sonnymba.springcorelab.core;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

class LabContextsTest {

    @Configuration
    static class SampleConfig {
        @Bean
        Greeter greeter(@Value("${city}") String city, Trace trace) {
            trace.info("factory method called");
            return new Greeter(city);
        }
    }

    static final class Greeter {
        final String city;
        Greeter(String city) { this.city = city; }
    }

    @Test
    void exposesTraceParametersAndRecordsBeans() {
        Trace trace = new Trace();
        try (AnnotationConfigApplicationContext ctx = LabContexts.annotations(trace, Map.of("city", "Yaoundé"), SampleConfig.class)) {
            assertThat(ctx.getBean(Greeter.class).city).isEqualTo("Yaoundé");
            assertThat(ctx.getBean(LabContexts.TRACE_BEAN)).isSameAs(trace);
        }
        assertThat(trace.messages(TraceStep.Kind.INFO)).containsExactly("factory method called");
        assertThat(trace.messages(TraceStep.Kind.CONTAINER))
                .anyMatch(m -> m.startsWith("new AnnotationConfigApplicationContext(SampleConfig.class)"))
                .anyMatch(m -> m.startsWith("Bean 'greeter' ready (Greeter"));
    }
}
