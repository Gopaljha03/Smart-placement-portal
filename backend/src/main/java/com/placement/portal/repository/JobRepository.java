package com.placement.portal.repository;

import com.placement.portal.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByRecruiterId(Long recruiterId);
    List<Job> findByIsActiveTrue();
    List<Job> findByCompanyName(String companyName);
    List<Job> findByMinCgpaLessThanEqual(Double cgpa);
    List<Job> findByJobTitleContainingIgnoreCase(String keyword);
}
