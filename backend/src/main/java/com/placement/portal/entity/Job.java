package com.placement.portal.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "jobs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String jobTitle;

    @Column(nullable = false)
    private String companyName;

    @Column(length = 1000)
    private String description;

    @Column(length = 500)
    private String requiredSkills;

    @Column(nullable = false)
    private Double minCgpa;

    @Column(nullable = false)
    private Double salary;

    @Column(nullable = false)
    private Integer numberOfOpenings;

    @Column(length = 255)
    private String location;

    @Column(length = 255)
    private String jobType; // Full-time, Internship, etc.

    @Column(nullable = false)
    private Long recruiterId;

    @Column(nullable = false)
    private Boolean isActive = true;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @Column
    private LocalDateTime closingDate;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
