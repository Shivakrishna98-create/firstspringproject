package com.embark.Firstspringproject;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class first {
    @GetMapping("/first")
    public String firstexample() {
        return "first project in springboot";

    }
}
