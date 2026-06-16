package com.placement.portal.controller;

import com.placement.portal.dto.StudentDTO;
import com.placement.portal.security.CustomUserDetails;
import com.placement.portal.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
@Slf4j
@CrossOrigin(origins = "*", maxAge = 3600)
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/profile")
    public ResponseEntity<?> getProfile(Authentication authentication) {
        try {
            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
            StudentDTO student = studentService.getStudentById(userDetails.getId())
                    .orElseThrow(() -> new RuntimeException("Student not found"));
            return ResponseEntity.ok(student);
        } catch (Exception ex) {
            log.error("Error fetching student profile", ex);
            return ResponseEntity.badRequest().body("Error: " + ex.getMessage());
        }
    }

    @PutMapping("/profile")
    public ResponseEntity<?> updateProfile(Authentication authentication, @RequestBody StudentDTO studentDTO) {
        try {
            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
            StudentDTO updated = studentService.updateStudent(userDetails.getId(), studentDTO);
            return ResponseEntity.ok(updated);
        } catch (Exception ex) {
            log.error("Error updating student profile", ex);
            return ResponseEntity.badRequest().body("Error: " + ex.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable Long id) {
        try {
            StudentDTO student = studentService.getStudentById(id)
                    .orElseThrow(() -> new RuntimeException("Student not found"));
            return ResponseEntity.ok(student);
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body("Error: " + ex.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllStudents() {
        try {
            List<StudentDTO> students = studentService.getAllStudents();
            return ResponseEntity.ok(students);
        } catch (Exception ex) {
            log.error("Error fetching all students", ex);
            return ResponseEntity.badRequest().body("Error: " + ex.getMessage());
        }
    }

    @GetMapping("/branch/{branch}")
    public ResponseEntity<?> getStudentsByBranch(@PathVariable String branch) {
        try {
            List<StudentDTO> students = studentService.getStudentsByBranch(branch);
            return ResponseEntity.ok(students);
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body("Error: " + ex.getMessage());
        }
    }
}
