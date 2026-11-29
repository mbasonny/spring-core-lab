package com.sonnymba.springcorelab.ioc.componentscan;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/** Scans this package for @Component classes and adds a second Employee through a @Bean method. */
@Configuration
@ComponentScan(basePackageClasses = ScanConfig.class)
public class ScanConfig {

    @Bean
    public Employee employee2() {
        return new Employee("Jean-Paul", "Essomba", 520_000L * 12);
    }
}
