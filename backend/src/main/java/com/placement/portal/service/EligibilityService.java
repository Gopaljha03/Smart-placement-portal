package com.placement.portal.service;

import java.util.List;

public interface EligibilityService {
    boolean isStudentEligibleForJob(Long studentId, Long jobId);
    List<Long> getEligibleJobIdsForStudent(Long studentId);
    List<Long> getEligibleStudentIdsForJob(Long jobId);
    double calculateMatchScore(Long studentId, Long jobId);
}
