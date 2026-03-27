package io.github.lock4j;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackageClasses = RedissonAutoConfiguration.class)
public class RedissonAutoConfiguration {
}
