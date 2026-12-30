package com.gaya3.WelcomeServiceAPI.controller;

import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeRestController {

    private final Environment environment;

    public WelcomeRestController(Environment environment) {
        this.environment = environment;
    }

    @GetMapping("/welcome")
    public String getWelcomeMsg() {

        return "Welcome from Welcome API 🙋‍♀️🙋‍♀️ ........"
                + environment.getProperty("server.port");
    }
}