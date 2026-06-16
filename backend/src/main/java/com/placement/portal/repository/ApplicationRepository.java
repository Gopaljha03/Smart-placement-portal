package com.placement.portal.repository;

import com.placement.portal.entity.Application;
import com.placement.portal.entity.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByStudentId(Long studentId);
    List<Application> findByJobId(Long jobId);
    Optional<Application> findByStudentIdAndJobId(Long studentId, Long jobId);
    List<Application> findByStatus(ApplicationStatus status);
    Long countByStudentIdAndStatus(Long studentId, ApplicationStatus status);
}
