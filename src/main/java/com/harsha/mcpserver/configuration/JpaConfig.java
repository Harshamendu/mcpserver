package com.amcn.mcpserver.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(basePackages = "com.amcn.mcpserver.repository")
public class JpaConfig {}
