package com.sonnymba.springcorelab.ioc.lifecycle;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

import com.sonnymba.springcorelab.core.Trace;

/**
 * A (sandbox) Mobile Money gateway client that opens and closes connections.
 * It uses every lifecycle hook so the order the container calls them can be observed.
 */
public class PaymentGatewayClient implements InitializingBean, DisposableBean {

    private final Trace trace;
    private String endpoint;

    public PaymentGatewayClient(Trace trace) {
        this.trace = trace;
        trace.lifecycle("1. constructor — dependencies passed as constructor arguments");
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        trace.lifecycle("2. setter — property endpoint=" + endpoint);
    }

    @PostConstruct
    public void postConstruct() {
        trace.lifecycle("3. @PostConstruct");
    }

    @Override
    public void afterPropertiesSet() {
        trace.lifecycle("4. InitializingBean.afterPropertiesSet()");
    }

    public void connect() {
        trace.lifecycle("5. custom initMethod connect() — sandbox connection opened to " + endpoint);
    }

    public String ping() {
        return "PONG from " + endpoint;
    }

    @PreDestroy
    public void preDestroy() {
        trace.lifecycle("6. @PreDestroy");
    }

    @Override
    public void destroy() {
        trace.lifecycle("7. DisposableBean.destroy()");
    }

    public void disconnect() {
        trace.lifecycle("8. custom destroyMethod disconnect() — connection closed");
    }
}
