package com.placement.portal.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recruiters")
@Slf4j
@CrossOrigin(origins = "*", maxAge = 3600)
public class RecruiterController {

    @GetMapping("/{id}")
    public String getRecruiter(@PathVariable Long id) {
        return "Recruiter " + id;
    }

    // TODO: Implement recruiter endpoints
}
