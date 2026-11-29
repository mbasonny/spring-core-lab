package com.sonnymba.springcorelab.injection.notification;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackageClasses = NotificationConfig.class)
public class NotificationConfig {
}
