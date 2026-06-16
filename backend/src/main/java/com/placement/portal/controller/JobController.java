package com.placement.portal.controller;

import com.placement.portal.dto.JobDTO;
import com.placement.portal.security.CustomUserDetails;
import com.placement.portal.service.JobService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@Slf4j
@CrossOrigin(origins = "*", maxAge = 3600)
public class JobController {

    @Autowired
    private JobService jobService;

    @GetMapping
    public ResponseEntity<?> getAllJobs() {
        try {
            List<JobDTO> jobs = jobService.getAllJobs();
            return ResponseEntity.ok(jobs);
        } catch (Exception ex) {
            log.error("Error fetching all jobs", ex);
            return ResponseEntity.badRequest().body("Error: " + ex.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getJobById(@PathVariable Long id) {
        try {
            JobDTO job = jobService.getJobById(id)
                    .orElseThrow(() -> new RuntimeException("Job not found"));
            return ResponseEntity.ok(job);
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body("Error: " + ex.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> createJob(Authentication authentication, @RequestBody JobDTO jobDTO) {
        try {
            // Verify user is a recruiter
            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
            if (!"RECRUITER".equals(userDetails.getRole())) {
                return ResponseEntity.status(403).body("Only recruiters can post jobs");
            }

            jobDTO.setRecruiterId(userDetails.getId());
            JobDTO createdJob = jobService.createJob(jobDTO);
            return ResponseEntity.ok(createdJob);
        } catch (Exception ex) {
            log.error("Error creating job", ex);
            return ResponseEntity.badRequest().body("Error: " + ex.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateJob(@PathVariable Long id, @RequestBody JobDTO jobDTO) {
        try {
            JobDTO updatedJob = jobService.updateJob(id, jobDTO);
            return ResponseEntity.ok(updatedJob);
        } catch (Exception ex) {
            log.error("Error updating job", ex);
            return ResponseEntity.badRequest().body("Error: " + ex.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteJob(@PathVariable Long id) {
        try {
            jobService.deleteJob(id);
            return ResponseEntity.ok("Job deleted successfully");
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body("Error: " + ex.getMessage());
        }
    }

    @GetMapping("/recruiter/my-jobs")
    public ResponseEntity<?> getRecruiterJobs(Authentication authentication) {
        try {
            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
            List<JobDTO> jobs = jobService.getJobsByRecruiterId(userDetails.getId());
            return ResponseEntity.ok(jobs);
        } catch (Exception ex) {
            log.error("Error fetching recruiter jobs", ex);
            return ResponseEntity.badRequest().body("Error: " + ex.getMessage());
        }
    }
}
