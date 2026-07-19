package com.antran.primary_school_scheduler.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/health")
@RequiredArgsConstructor
public class HeathController {

    @GetMapping
    public String healthCheck() {
        return "OK";
    }
}
