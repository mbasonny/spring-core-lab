package com.sonnymba.springcorelab.ioc.lifecycle;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.sonnymba.springcorelab.core.Trace;

@Configuration
public class LifecycleConfig {

    /** {@code labTrace} is the run's Trace, registered by LabContexts as a singleton bean. */
    @Bean(initMethod = "connect", destroyMethod = "disconnect")
    public PaymentGatewayClient paymentGatewayClient(Trace labTrace) {
        PaymentGatewayClient client = new PaymentGatewayClient(labTrace);
        client.setEndpoint("https://sandbox.momo.example/v1");
        return client;
    }
}
