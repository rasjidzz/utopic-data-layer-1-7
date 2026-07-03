package com.risjad.springdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class SpringDemoController {

    @GetMapping()
    public String hello() {
        return "Hellowwww";
    }

}
