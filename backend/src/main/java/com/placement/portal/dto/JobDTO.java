package com.placement.portal.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobDTO {
    private Long id;
    private String jobTitle;
    private String companyName;
    private String description;
    private String requiredSkills;
    private Double minCgpa;
    private Double salary;
    private Integer numberOfOpenings;
    private String location;
    private String jobType;
    private Long recruiterId;
    private Boolean isActive;
    private String closingDate;
}
