package com.university.lostandfound;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class StartupListener {

    private final Environment env;

    public StartupListener(Environment env) {
        this.env = env;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void logStartupInfo() {
        String port = env.getProperty("local.server.port");
        System.out.println("\n=== Application started on http://localhost:" + port + "/ ===\n");
    }
}
