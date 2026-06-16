package com.placement.portal.service.impl;

import com.placement.portal.entity.Job;
import com.placement.portal.entity.Student;
import com.placement.portal.repository.JobRepository;
import com.placement.portal.repository.StudentRepository;
import com.placement.portal.service.EligibilityService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class EligibilityServiceImpl implements EligibilityService {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public boolean isStudentEligibleForJob(Long studentId, Long jobId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        // Check CGPA eligibility
        if (student.getCgpa() < job.getMinCgpa()) {
            log.debug("Student {} not eligible for job {} due to CGPA", studentId, jobId);
            return false;
        }

        return true;
    }

    @Override
    public List<Long> getEligibleJobIdsForStudent(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        return jobRepository.findByIsActiveTrue().stream()
                .filter(job -> job.getMinCgpa() <= student.getCgpa())
                .map(Job::getId)
                .collect(Collectors.toList());
    }

    @Override
    public List<Long> getEligibleStudentIdsForJob(Long jobId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        return studentRepository.findByCgpaGreaterThanEqual(job.getMinCgpa()).stream()
                .map(Student::getId)
                .collect(Collectors.toList());
    }

    @Override
    public double calculateMatchScore(Long studentId, Long jobId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        double score = 0.0;

        // CGPA based score (0-50 points)
        if (student.getCgpa() >= job.getMinCgpa()) {
            double cgpaScore = (student.getCgpa() / 10.0) * 50;
            score += Math.min(cgpaScore, 50);
        }

        // Skills match score (0-50 points)
        if (student.getSkills() != null && job.getRequiredSkills() != null) {
            List<String> studentSkills = Arrays.stream(student.getSkills().split(","))
                    .map(String::trim).collect(Collectors.toList());
            List<String> requiredSkills = Arrays.stream(job.getRequiredSkills().split(","))
                    .map(String::trim).collect(Collectors.toList());

            long matchedSkills = studentSkills.stream()
                    .filter(skill -> requiredSkills.stream()
                            .anyMatch(req -> req.equalsIgnoreCase(skill)))
                    .count();

            double skillScore = (matchedSkills / (double) requiredSkills.size()) * 50;
            score += Math.min(skillScore, 50);
        }

        return score;
    }
}
