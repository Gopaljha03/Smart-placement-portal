package com.placement.portal.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@Slf4j
@CrossOrigin(origins = "*", maxAge = 3600)
public class AdminController {

    @GetMapping("/dashboard")
    public String getDashboard() {
        return "Admin Dashboard";
    }

    // TODO: Implement admin endpoints
}
