package com.example.smssimulator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

@SpringBootApplication
@EnableScheduling
public class SmsSimulatorApplication {
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(SmsSimulatorApplication.class);
        app.addInitializers(SmsSimulatorApplication::createDataDirectory);
        app.run(args);
    }

    // SQLite creates the database file but not its parent directory.
    private static void createDataDirectory(ConfigurableApplicationContext context) {
        Path dir = Path.of(context.getEnvironment().getRequiredProperty("sms.data-dir"));
        try {
            Files.createDirectories(dir);
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot create data directory " + dir.toAbsolutePath(), e);
        }
    }
}
