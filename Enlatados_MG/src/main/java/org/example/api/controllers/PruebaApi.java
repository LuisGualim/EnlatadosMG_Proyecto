package org.example.api.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PruebaApi {

    @GetMapping("/")
    public String home() {
        return "API Enlatados MG funcionando correctamente";
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}