package com.inulivion.nequoia.groom;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = "com.inulivion.nequoia")
@EntityScan(basePackages = "com.inulivion.nequoia")
@EnableJpaRepositories(basePackages = "com.inulivion.nequoia")
public class NequoiaAdminApiApplication {

    public static void main(String[] args) {
        org.springframework.boot.SpringApplication.run(NequoiaAdminApiApplication.class, args);
    }
}
