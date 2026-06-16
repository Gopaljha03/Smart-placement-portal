package com.placement.portal.service;

import com.placement.portal.dto.JobDTO;
import java.util.List;
import java.util.Optional;

public interface JobService {
    JobDTO createJob(JobDTO jobDTO);
    JobDTO updateJob(Long id, JobDTO jobDTO);
    Optional<JobDTO> getJobById(Long id);
    List<JobDTO> getAllJobs();
    List<JobDTO> getJobsByRecruiterId(Long recruiterId);
    List<JobDTO> getJobsByCompanyName(String companyName);
    List<JobDTO> getEligibleJobsForStudent(Long studentId);
    void deleteJob(Long id);
    void closeJob(Long id);
}
