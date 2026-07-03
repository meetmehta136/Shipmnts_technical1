package com.interview.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point. Nothing to edit here on the day — this class just boots
 * Spring, which auto-discovers every @RestController, @Repository, and
 * @Entity under this package (component scanning is recursive by default
 * from wherever this class lives).
 *
 * If tomorrow's problem statement needs a different root package name,
 * rename the package everywhere consistently (IDE "rename package" refactor
 * handles this in one shot) — don't hand-edit each file.
 */
@SpringBootApplication
public class ApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(ApiApplication.class, args);
    }
}
