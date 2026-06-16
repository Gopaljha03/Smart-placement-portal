package com.placement.portal.repository;

import com.placement.portal.entity.Recruiter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface RecruiterRepository extends JpaRepository<Recruiter, Long> {
    Optional<Recruiter> findByEmail(String email);
    List<Recruiter> findByIsVerifiedTrue();
    List<Recruiter> findByIsActiveTrue();
    Optional<Recruiter> findByCompanyName(String companyName);
}
