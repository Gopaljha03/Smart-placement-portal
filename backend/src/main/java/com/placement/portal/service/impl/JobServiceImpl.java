package com.placement.portal.service.impl;

import com.placement.portal.dto.JobDTO;
import com.placement.portal.entity.Job;
import com.placement.portal.entity.Student;
import com.placement.portal.repository.JobRepository;
import com.placement.portal.repository.StudentRepository;
import com.placement.portal.service.JobService;
import com.placement.portal.service.EligibilityService;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
public class JobServiceImpl implements JobService {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private EligibilityService eligibilityService;

    @Override
    public JobDTO createJob(JobDTO jobDTO) {
        Job job = modelMapper.map(jobDTO, Job.class);
        job = jobRepository.save(job);
        log.info("Job created with ID: {}", job.getId());
        return modelMapper.map(job, JobDTO.class);
    }

    @Override
    public JobDTO updateJob(Long id, JobDTO jobDTO) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found with ID: " + id));
        
        modelMapper.map(jobDTO, job);
        job = jobRepository.save(job);
        log.info("Job updated with ID: {}", id);
        return modelMapper.map(job, JobDTO.class);
    }

    @Override
    public Optional<JobDTO> getJobById(Long id) {
        return jobRepository.findById(id)
                .map(job -> modelMapper.map(job, JobDTO.class));
    }

    @Override
    public List<JobDTO> getAllJobs() {
        return jobRepository.findByIsActiveTrue().stream()
                .map(job -> modelMapper.map(job, JobDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<JobDTO> getJobsByRecruiterId(Long recruiterId) {
        return jobRepository.findByRecruiterId(recruiterId).stream()
                .map(job -> modelMapper.map(job, JobDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<JobDTO> getJobsByCompanyName(String companyName) {
        return jobRepository.findByCompanyName(companyName).stream()
                .map(job -> modelMapper.map(job, JobDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<JobDTO> getEligibleJobsForStudent(Long studentId) {
        return jobRepository.findByIsActiveTrue().stream()
                .filter(job -> eligibilityService.isStudentEligibleForJob(studentId, job.getId()))
                .map(job -> modelMapper.map(job, JobDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteJob(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found with ID: " + id));
        job.setIsActive(false);
        jobRepository.save(job);
        log.info("Job deleted with ID: {}", id);
    }

    @Override
    public void closeJob(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found with ID: " + id));
        job.setIsActive(false);
        jobRepository.save(job);
        log.info("Job closed with ID: {}", id);
    }
}
