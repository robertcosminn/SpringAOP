package org.example.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@ComponentScan(basePackages = {"org.example.services", "org.example.aspects"})
@EnableAspectJAutoProxy                 //enabling aspects in Spring, asta reprezinta acest annotation
public class ProjectConfiguration {
}
