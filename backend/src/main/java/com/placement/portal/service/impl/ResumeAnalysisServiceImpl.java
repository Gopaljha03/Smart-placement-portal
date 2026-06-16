package com.placement.portal.service.impl;

import com.placement.portal.entity.Student;
import com.placement.portal.repository.StudentRepository;
import com.placement.portal.service.ResumeAnalysisService;
import lombok.extern.slf4j.Slf4j;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

@Service
@Slf4j
public class ResumeAnalysisServiceImpl implements ResumeAnalysisService {

    @Value("${file.upload-dir:./uploads}")
    private String uploadDir;

    @Autowired
    private StudentRepository studentRepository;

    private static final List<String> COMMON_SKILLS = Arrays.asList(
        "java", "python", "javascript", "sql", "spring boot", "react", "angular",
        "html", "css", "nodejs", "mongodb", "postgresql", "git", "docker",
        "kubernetes", "aws", "azure", "gcp", "microservices", "rest api"
    );

    @Override
    public String uploadResume(MultipartFile file, Long studentId) {
        try {
            // Validate student exists
            Student student = studentRepository.findById(studentId)
                    .orElseThrow(() -> new RuntimeException("Student not found"));

            // Create upload directory if it doesn't exist
            Files.createDirectories(Paths.get(uploadDir));

            // Generate filename
            String filename = "resume_" + studentId + "_" + System.currentTimeMillis() + ".pdf";
            Path filepath = Paths.get(uploadDir, filename);

            // Save file
            Files.write(filepath, file.getBytes());

            // Update student's resume path
            student.setResumePath(filepath.toString());
            studentRepository.save(student);

            log.info("Resume uploaded for student {}: {}", studentId, filename);
            return filepath.toString();
        } catch (IOException ex) {
            log.error("Error uploading resume for student {}", studentId, ex);
            throw new RuntimeException("Resume upload failed", ex);
        }
    }

    @Override
    public String extractTextFromResume(String filePath) {
        try {
            File file = new File(filePath);
            if (!file.exists()) {
                throw new RuntimeException("Resume file not found: " + filePath);
            }

            PDDocument document = PDDocument.load(file);
            PDFTextStripper stripper = new PDFTextStripper();
            String text = stripper.getText(document);
            document.close();

            log.debug("Text extracted from resume: {} characters", text.length());
            return text;
        } catch (IOException ex) {
            log.error("Error extracting text from resume: {}", filePath, ex);
            throw new RuntimeException("Text extraction failed", ex);
        }
    }

    @Override
    public Set<String> extractSkillsFromResume(String filePath) {
        try {
            String resumeText = extractTextFromResume(filePath).toLowerCase();
            Set<String> foundSkills = new HashSet<>();

            for (String skill : COMMON_SKILLS) {
                if (resumeText.contains(skill.toLowerCase())) {
                    foundSkills.add(skill);
                }
            }

            log.debug("Found {} skills in resume", foundSkills.size());
            return foundSkills;
        } catch (Exception ex) {
            log.error("Error extracting skills from resume: {}", filePath, ex);
            throw new RuntimeException("Skill extraction failed", ex);
        }
    }

    @Override
    public double calculateSkillMatch(Long studentId, Long jobId) {
        // This would be implemented to match skills from resume with job requirements
        // For now, returning a placeholder
        return 0.0;
    }

    @Override
    public void deleteResume(String filePath) {
        try {
            Files.deleteIfExists(Paths.get(filePath));
            log.info("Resume deleted: {}", filePath);
        } catch (IOException ex) {
            log.error("Error deleting resume: {}", filePath, ex);
            throw new RuntimeException("Resume deletion failed", ex);
        }
    }
}
