package com.sonnymba.springcorelab.ioc.exercises;

import static com.sonnymba.springcorelab.ioc.exercises.IocSources.JAVA;
import static com.sonnymba.springcorelab.ioc.exercises.IocSources.RES;

import java.util.Map;

import org.springframework.context.support.AbstractApplicationContext;

import com.sonnymba.springcorelab.core.ConfigStyle;
import com.sonnymba.springcorelab.core.ExerciseInfo;
import com.sonnymba.springcorelab.core.LabContexts;
import com.sonnymba.springcorelab.core.LabExercise;
import com.sonnymba.springcorelab.core.LabModule;
import com.sonnymba.springcorelab.core.ParameterSpec;
import com.sonnymba.springcorelab.core.Trace;
import com.sonnymba.springcorelab.ioc.componentscan.Employee;
import com.sonnymba.springcorelab.ioc.componentscan.Manager;
import com.sonnymba.springcorelab.ioc.componentscan.ScanConfig;

/** 2.3 — Component scanning, {@code @Value} and {@code @Qualifier}. */
public class ComponentScanExercise implements LabExercise {

    @Override
    public ExerciseInfo info() {
        return ExerciseInfo.builder("ioc-component-scan")
                .module(LabModule.IOC, 3)
                .title("Component scanning")
                .concept("Classes annotated with @Component are discovered automatically. Employee gets its fields from @Value "
                        + "(a literal and a SpEL expression); Manager asks for employee1 among two Employee beans with @Qualifier.")
                .takeaway("Scanning removes boilerplate declarations. The same scan can be triggered by @ComponentScan "
                        + "or by <context:component-scan/> in XML — the resulting container is identical.")
                .configStyle(ConfigStyle.ANNOTATIONS)
                .parameters(ParameterSpec.choice("bootstrap", "Bootstrap with", "annotations", "annotations", "xml"))
                .sources(JAVA + "componentscan/ScanConfig.java", JAVA + "componentscan/Employee.java",
                        JAVA + "componentscan/Manager.java", RES + "ioc/componentBeanScan.xml")
                .build();
    }

    @Override
    public String execute(Map<String, String> params, Trace trace) {
        try (AbstractApplicationContext context = "xml".equals(params.get("bootstrap"))
                ? LabContexts.xml(trace, params, "ioc/componentBeanScan.xml")
                : LabContexts.annotations(trace, params, ScanConfig.class)) {
            Map<String, Employee> employees = context.getBeansOfType(Employee.class);
            employees.forEach((name, employee) -> trace.info("Employee bean '" + name + "': " + employee));
            Manager manager = context.getBean(Manager.class);
            trace.inject("@Qualifier(\"employee1\") selected " + manager.getEmployee().getFirstName()
                    + " among " + employees.size() + " Employee candidates");
            trace.output(manager.toString());
            return manager.toString();
        }
    }
}
