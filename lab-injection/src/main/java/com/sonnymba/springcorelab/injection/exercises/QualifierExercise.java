package com.sonnymba.springcorelab.injection.exercises;

import static com.sonnymba.springcorelab.injection.exercises.XmlInjectionExercise.JAVA;

import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.sonnymba.springcorelab.core.ConfigStyle;
import com.sonnymba.springcorelab.core.ExerciseInfo;
import com.sonnymba.springcorelab.core.LabContexts;
import com.sonnymba.springcorelab.core.LabExercise;
import com.sonnymba.springcorelab.core.LabModule;
import com.sonnymba.springcorelab.core.ParameterSpec;
import com.sonnymba.springcorelab.core.Trace;
import com.sonnymba.springcorelab.injection.notification.BroadcastService;
import com.sonnymba.springcorelab.injection.notification.FraudAlertService;
import com.sonnymba.springcorelab.injection.notification.NotificationConfig;
import com.sonnymba.springcorelab.injection.notification.ReceiptService;

/** 3.6 — Annotation-driven injection with several candidates: @Primary, @Qualifier and collections. */
public class QualifierExercise implements LabExercise {

    @Override
    public ExerciseInfo info() {
        return ExerciseInfo.builder("injection-qualifiers")
                .module(LabModule.INJECTION, 6)
                .title("@Primary, @Qualifier and collections")
                .concept("Two Notifier beans exist (sandbox SMS and e-mail). ReceiptService takes the @Primary one, FraudAlertService "
                        + "asks for 'emailNotifier' with @Qualifier, and BroadcastService injects List<Notifier> to get them all.")
                .takeaway("Several implementations of one interface are normal. Resolve the choice declaratively — @Primary for the "
                        + "default, @Qualifier for exceptions — instead of depending on concrete classes.")
                .configStyle(ConfigStyle.ANNOTATIONS)
                .parameters(ParameterSpec.choice("service", "Service", "receipt", "receipt", "fraud-alert", "broadcast"),
                        ParameterSpec.text("customer", "Customer", "Mireille Fotso"))
                .sources(JAVA + "notification/ReceiptService.java", JAVA + "notification/FraudAlertService.java",
                        JAVA + "notification/BroadcastService.java", JAVA + "notification/SmsNotifier.java",
                        JAVA + "notification/EmailNotifier.java")
                .build();
    }

    @Override
    public String execute(Map<String, String> params, Trace trace) {
        String customer = params.get("customer");
        try (AnnotationConfigApplicationContext context = LabContexts.annotations(trace, params, NotificationConfig.class)) {
            String result;
            switch (params.get("service")) {
                case "fraud-alert":
                    FraudAlertService alerts = context.getBean(FraudAlertService.class);
                    trace.inject("@Qualifier(\"emailNotifier\") → " + alerts.getNotifier().getClass().getSimpleName());
                    result = alerts.alert(customer);
                    break;
                case "broadcast":
                    BroadcastService broadcast = context.getBean(BroadcastService.class);
                    trace.inject("List<Notifier> → " + broadcast.getNotifiers().stream()
                            .map(n -> n.getClass().getSimpleName()).collect(Collectors.joining(", ")));
                    result = String.join(" | ", broadcast.broadcast(customer, "Maintenance prévue dimanche à 2 h."));
                    break;
                default:
                    ReceiptService receipts = context.getBean(ReceiptService.class);
                    trace.inject("No qualifier: @Primary wins → " + receipts.getNotifier().getClass().getSimpleName());
                    result = receipts.sendReceipt(customer, 25_000);
            }
            trace.output(result);
            return result;
        }
    }
}
