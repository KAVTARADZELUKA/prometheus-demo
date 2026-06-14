package com.example.demo.controller;

import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DemoController {

    private final UserService service;

    public DemoController(UserService service) {
        this.service = service;
    }

    @GetMapping("/hello")
    public String hello() {

        service.increment();

        return "Hello Grafana";
    }
}
