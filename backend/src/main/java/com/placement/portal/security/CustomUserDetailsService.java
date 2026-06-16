package com.placement.portal.security;

import com.placement.portal.entity.Student;
import com.placement.portal.entity.Recruiter;
import com.placement.portal.entity.Admin;
import com.placement.portal.repository.StudentRepository;
import com.placement.portal.repository.RecruiterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RecruiterRepository recruiterRepository;

    @Override
    public CustomUserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // Try to find student first
        Student student = studentRepository.findByEmail(email).orElse(null);
        if (student != null) {
            return new CustomUserDetails(
                student.getId(),
                student.getEmail(),
                student.getPassword(),
                student.getFirstName(),
                student.getRole().toString()
            );
        }

        // Try to find recruiter
        Recruiter recruiter = recruiterRepository.findByEmail(email).orElse(null);
        if (recruiter != null) {
            return new CustomUserDetails(
                recruiter.getId(),
                recruiter.getEmail(),
                recruiter.getPassword(),
                recruiter.getContactPersonName(),
                recruiter.getRole().toString()
            );
        }

        throw new UsernameNotFoundException("User not found with email: " + email);
    }
}
