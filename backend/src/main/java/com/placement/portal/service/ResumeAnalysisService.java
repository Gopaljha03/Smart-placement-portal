package com.placement.portal.service;

import org.springframework.web.multipart.MultipartFile;
import java.util.Set;

public interface ResumeAnalysisService {
    String uploadResume(MultipartFile file, Long studentId);
    String extractTextFromResume(String filePath);
    Set<String> extractSkillsFromResume(String filePath);
    double calculateSkillMatch(Long studentId, Long jobId);
    void deleteResume(String filePath);
}
