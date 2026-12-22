package com.example.appSpring_boot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class HelloControler {
    @GetMapping()
    public String hello() {
        return "Bem-vindo a nossa applicação";
    }
}
