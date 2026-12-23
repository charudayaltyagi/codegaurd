package com.codeguard.mini;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Starts the CodeGuard Mini Spring Boot application. */
@SpringBootApplication
public class CodeGuardApplication {

    /** Launches the embedded web server and the application. */
    public static void main(String[] args) {
        SpringApplication.run(CodeGuardApplication.class, args);
    }
}
