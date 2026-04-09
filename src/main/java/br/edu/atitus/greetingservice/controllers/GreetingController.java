package br.edu.atitus.greetingservice.controllers;

import br.edu.atitus.greetingservice.configs.GreetingConfig;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/greeting")
public class GreetingController {

    private final GreetingConfig config;

    public GreetingController(GreetingConfig config) {
        this.config = config;
    }

    @GetMapping({"", "/"})
    public String getGreeting(@RequestParam(required = false) String name) {
        if (name == null || name.isEmpty()) {
            name = config.getDefaultName();
        }
        return String.format("%s %s!!!", config.getGreeting(), name);
    }

    @GetMapping("/{name}")
    public String getGreetingByPath(@PathVariable String name) {
        if (name == null || name.isEmpty()) {
            name = config.getDefaultName();
        }
        return String.format("%s %s!!!", config.getGreeting(), name);
    }

    @PostMapping
    public String postGreeting(@RequestBody NameRequest request) {
        String name = request.getName();
        if (name == null || name.isEmpty()) {
            name = config.getDefaultName();
        }
        return String.format("%s %s!!!", config.getGreeting(), name);
    }

    static class NameRequest {
        private String name;
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
    }
}
