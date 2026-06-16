package com.placement.portal.controller;

import com.placement.portal.dto.LoginRequest;
import com.placement.portal.dto.LoginResponse;
import com.placement.portal.dto.RegisterRequest;
import com.placement.portal.entity.Student;
import com.placement.portal.entity.Recruiter;
import com.placement.portal.entity.Admin;
import com.placement.portal.entity.UserRole;
import com.placement.portal.repository.StudentRepository;
import com.placement.portal.repository.RecruiterRepository;
import com.placement.portal.security.JwtUtil;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Slf4j
@CrossOrigin(origins = "*", maxAge = 3600)
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RecruiterRepository recruiterRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getEmail(),
                            loginRequest.getPassword()
                    )
            );

            String jwt = jwtUtil.generateToken(authentication);

            // Fetch user details
            Student student = studentRepository.findByEmail(loginRequest.getEmail()).orElse(null);
            if (student != null) {
                return ResponseEntity.ok(LoginResponse.builder()
                        .token(jwt)
                        .id(student.getId())
                        .email(student.getEmail())
                        .role(student.getRole().toString())
                        .firstName(student.getFirstName())
                        .lastName(student.getLastName())
                        .build());
            }

            Recruiter recruiter = recruiterRepository.findByEmail(loginRequest.getEmail()).orElse(null);
            if (recruiter != null) {
                return ResponseEntity.ok(LoginResponse.builder()
                        .token(jwt)
                        .id(recruiter.getId())
                        .email(recruiter.getEmail())
                        .role(recruiter.getRole().toString())
                        .firstName(recruiter.getContactPersonName())
                        .build());
            }

            return ResponseEntity.badRequest().body("User not found");
        } catch (Exception ex) {
            log.error("Login failed for email: {}", loginRequest.getEmail(), ex);
            return ResponseEntity.badRequest().body("Login failed: " + ex.getMessage());
        }
    }

    @PostMapping("/register/student")
    public ResponseEntity<?> registerStudent(@Valid @RequestBody RegisterRequest registerRequest) {
        try {
            // Check if email already exists
            if (studentRepository.findByEmail(registerRequest.getEmail()).isPresent()) {
                return ResponseEntity.badRequest().body("Email already registered");
            }

            Student student = Student.builder()
                    .email(registerRequest.getEmail())
                    .password(passwordEncoder.encode(registerRequest.getPassword()))
                    .firstName(registerRequest.getFirstName())
                    .lastName(registerRequest.getLastName())
                    .role(UserRole.STUDENT)
                    .isActive(true)
                    .build();

            student = studentRepository.save(student);
            log.info("Student registered with email: {}", registerRequest.getEmail());

            return ResponseEntity.ok("Student registered successfully. ID: " + student.getId());
        } catch (Exception ex) {
            log.error("Registration failed for email: {}", registerRequest.getEmail(), ex);
            return ResponseEntity.badRequest().body("Registration failed: " + ex.getMessage());
        }
    }

    @PostMapping("/register/recruiter")
    public ResponseEntity<?> registerRecruiter(@Valid @RequestBody RegisterRequest registerRequest) {
        try {
            // Check if email already exists
            if (recruiterRepository.findByEmail(registerRequest.getEmail()).isPresent()) {
                return ResponseEntity.badRequest().body("Email already registered");
            }

            Recruiter recruiter = Recruiter.builder()
                    .email(registerRequest.getEmail())
                    .password(passwordEncoder.encode(registerRequest.getPassword()))
                    .contactPersonName(registerRequest.getFirstName())
                    .companyName(registerRequest.getLastName())
                    .role(UserRole.RECRUITER)
                    .isActive(true)
                    .isVerified(false)
                    .build();

            recruiter = recruiterRepository.save(recruiter);
            log.info("Recruiter registered with email: {}", registerRequest.getEmail());

            return ResponseEntity.ok("Recruiter registered successfully. ID: " + recruiter.getId());
        } catch (Exception ex) {
            log.error("Recruiter registration failed for email: {}", registerRequest.getEmail(), ex);
            return ResponseEntity.badRequest().body("Registration failed: " + ex.getMessage());
        }
    }
}
