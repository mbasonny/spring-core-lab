package com.sonnymba.springcorelab.ioc.javaconfig;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Java-based configuration: each {@code @Bean} method is a factory the container calls.
 * Unlike XML, a factory method can contain logic — here it picks the formatter from a property.
 */
@Configuration
public class WelcomeConfig {

    @Bean
    public MessageFormatter messageFormatter(@Value("${tone:formal}") String tone) {
        return "friendly".equals(tone) ? new FriendlyFormatter() : new FormalFormatter();
    }

    @Bean
    public WelcomeService welcomeService(MessageFormatter messageFormatter) {
        return new WelcomeService(messageFormatter);
    }
}
