package com.placement.portal.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "eligibility_criteria")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EligibilityCriteria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long jobId;

    @Column(nullable = false)
    private Double minCgpa;

    @Column(length = 500)
    private String requiredSkills;

    @Column(nullable = false)
    private Integer minBacklogCount = 0;

    @Column(length = 255)
    private String allowedBranches;

    @Column
    private Boolean gateRequired = false;

    @Column(length = 500)
    private String additionalRequirements;
}
