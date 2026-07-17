package com.example.springdockerdemo.api.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/v1/hello")
public class HelloController {

    private final Logger logger = LoggerFactory.getLogger(HelloController.class.getName());

    @GetMapping
    public String hello() {
        String msg = "Hello container";
        logger.debug("This is a debug: {}", msg);
        logger.info("This is a info: {}", msg);
        logger.error("This is a error: {}", msg);
        logger.warn("This is a warn: {}", msg);

        System.out.println();
        return "Hello";
    }
}
