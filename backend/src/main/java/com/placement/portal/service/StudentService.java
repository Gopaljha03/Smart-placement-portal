package com.placement.portal.service;

import com.placement.portal.dto.StudentDTO;
import java.util.List;
import java.util.Optional;

public interface StudentService {
    StudentDTO createStudent(StudentDTO studentDTO);
    StudentDTO updateStudent(Long id, StudentDTO studentDTO);
    Optional<StudentDTO> getStudentById(Long id);
    Optional<StudentDTO> getStudentByEmail(String email);
    Optional<StudentDTO> getStudentByRollNumber(String rollNumber);
    List<StudentDTO> getAllStudents();
    List<StudentDTO> getStudentsByBranch(String branch);
    List<StudentDTO> getStudentsByMinCGPA(Double cgpa);
    void deleteStudent(Long id);
}
