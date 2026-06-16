package com.placement.portal.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentDTO {
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private String rollNumber;
    private Double cgpa;
    private String skills;
    private String bio;
    private String resumePath;
    private String branch;
    private Integer graduationYear;
    private Boolean isActive;
}
