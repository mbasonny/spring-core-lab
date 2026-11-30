package com.sonnymba.springcorelab.core;

import java.util.Map;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.env.MapPropertySource;
import org.springframework.util.ClassUtils;

/**
 * Factory for the isolated application contexts used by exercises.
 * <p>
 * Every context created here:
 * <ul>
 *     <li>exposes the run's {@link Trace} as a singleton bean named {@value #TRACE_BEAN}, so beans can report lifecycle events;</li>
 *     <li>exposes the exercise parameters as the highest-priority property source (resolvable with {@code ${...}});</li>
 *     <li>registers a {@link BeanPostProcessor} that records each bean the container finishes wiring.</li>
 * </ul>
 * The caller owns the context and must close it (use try-with-resources).
 */
public final class LabContexts {

    public static final String TRACE_BEAN = "labTrace";
    private static final String PARAMS_SOURCE = "labParameters";

    private LabContexts() {
    }

    /** Creates and refreshes a context from XML files found on the classpath. */
    public static ClassPathXmlApplicationContext xml(Trace trace, Map<String, String> params, String... locations) {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext();
        context.setConfigLocations(locations);
        trace.container("new ClassPathXmlApplicationContext(" + String.join(", ", locations) + ")");
        prepare(context, trace, params);
        context.refresh();
        return context;
    }

    /** Creates and refreshes a context from {@code @Configuration} / {@code @Component} classes. */
    public static AnnotationConfigApplicationContext annotations(Trace trace, Map<String, String> params, Class<?>... classes) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
        StringBuilder names = new StringBuilder();
        for (Class<?> type : classes) {
            names.append(names.length() == 0 ? "" : ", ").append(type.getSimpleName()).append(".class");
        }
        trace.container("new AnnotationConfigApplicationContext(" + names + ")");
        context.register(classes);
        prepare(context, trace, params);
        context.refresh();
        return context;
    }

    private static void prepare(AbstractApplicationContext context, Trace trace, Map<String, String> params) {
        context.getEnvironment().getPropertySources()
                .addFirst(new MapPropertySource(PARAMS_SOURCE, Map.copyOf(params)));
        context.addBeanFactoryPostProcessor(beanFactory -> {
            beanFactory.registerSingleton(TRACE_BEAN, trace);
            beanFactory.addBeanPostProcessor(new TracingPostProcessor(trace, beanFactory));
        });
    }

    /** Records "bean ready" events, skipping Spring's own infrastructure beans. */
    private static final class TracingPostProcessor implements BeanPostProcessor {
        private final Trace trace;
        private final ConfigurableListableBeanFactory beanFactory;

        private TracingPostProcessor(Trace trace, ConfigurableListableBeanFactory beanFactory) {
            this.trace = trace;
            this.beanFactory = beanFactory;
        }

        @Override
        public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
            Class<?> type = ClassUtils.getUserClass(bean);
            String packageName = type.getPackageName();
            if (packageName.startsWith("com.sonnymba.springcorelab") && !(bean instanceof Trace)) {
                String scope = "";
                if (beanFactory.containsBeanDefinition(beanName)) {
                    BeanDefinition definition = beanFactory.getBeanDefinition(beanName);
                    scope = definition.isPrototype() ? "prototype" : definition.isSingleton() ? "singleton" : definition.getScope();
                }
                trace.container("Bean '" + beanName + "' ready (" + type.getSimpleName()
                        + (scope.isEmpty() ? "" : ", scope=" + scope) + ")");
            }
            return bean;
        }
    }
}
