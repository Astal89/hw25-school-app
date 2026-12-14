package ru.hogwarts.school.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/info")
public class InfoController {
    private final Environment env;

    public InfoController(Environment env) {
        this.env = env;
    }

    @GetMapping("/port")
    public String getPort() {
        return env.getProperty("server.port", "unknown");
    }
}
