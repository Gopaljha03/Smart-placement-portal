package com.placement.portal.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/applications")
@Slf4j
@CrossOrigin(origins = "*", maxAge = 3600)
public class ApplicationController {

    @GetMapping("/{id}")
    public String getApplication(@PathVariable Long id) {
        return "Application " + id;
    }

    // TODO: Implement application endpoints
}
