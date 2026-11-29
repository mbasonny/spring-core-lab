package com.sonnymba.springcorelab.injection.exercises;

import static com.sonnymba.springcorelab.injection.exercises.XmlInjectionExercise.JAVA;

import java.util.Map;

import com.sonnymba.springcorelab.core.ConfigStyle;
import com.sonnymba.springcorelab.core.ExerciseInfo;
import com.sonnymba.springcorelab.core.LabExercise;
import com.sonnymba.springcorelab.core.LabModule;
import com.sonnymba.springcorelab.core.ParameterSpec;
import com.sonnymba.springcorelab.core.Trace;
import com.sonnymba.springcorelab.injection.notification.LegacyReceiptService;
import com.sonnymba.springcorelab.injection.notification.Notifier;
import com.sonnymba.springcorelab.injection.notification.ReceiptService;

/** 3.7 — Why constructor injection makes code testable: unit-testing without any container. */
public class TestabilityExercise implements LabExercise {

    @Override
    public ExerciseInfo info() {
        return ExerciseInfo.builder("injection-testability")
                .module(LabModule.INJECTION, 7)
                .title("Testability: constructor vs field")
                .concept("No Spring context here — just what a unit test does: build the service with 'new' and a fake Notifier. "
                        + "ReceiptService (constructor injection) accepts the fake; LegacyReceiptService (@Autowired field) cannot.")
                .takeaway("With constructor injection the compiler tells you what a class needs and a test can supply it. Field "
                        + "injection hides dependencies and leaves 'new' objects broken outside the container.")
                .configStyle(ConfigStyle.PLAIN_JAVA)
                .parameters(ParameterSpec.choice("style", "Injection style", "constructor", "constructor", "field"))
                .sources(JAVA + "notification/ReceiptService.java", JAVA + "notification/LegacyReceiptService.java")
                .build();
    }

    @Override
    public String execute(Map<String, String> params, Trace trace) {
        Notifier fake = new Notifier() {
            @Override
            public String channel() {
                return "fake";
            }

            @Override
            public String send(String recipient, String message) {
                return "[fake notifier captured → " + recipient + "] " + message;
            }
        };
        if ("field".equals(params.get("style"))) {
            trace.info("LegacyReceiptService service = new LegacyReceiptService(); // no way to pass the fake");
            LegacyReceiptService legacy = new LegacyReceiptService();
            try {
                return legacy.sendReceipt("Test client", 1_000);
            } catch (NullPointerException ex) {
                trace.warn("NullPointerException: the @Autowired field 'notifier' is null outside the container");
                trace.info("A test would need ReflectionTestUtils.setField(...) or a full Spring context to work around it.");
                return "Field injection: object built with 'new' is unusable (NullPointerException)";
            }
        }
        trace.info("ReceiptService service = new ReceiptService(fakeNotifier);");
        ReceiptService service = new ReceiptService(fake);
        trace.inject("fake Notifier passed through the constructor — no container, no mocking framework needed");
        String result = service.sendReceipt("Test client", 1_000);
        trace.output(result);
        return result;
    }
}
