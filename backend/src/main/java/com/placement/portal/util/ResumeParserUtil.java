package com.placement.portal.util;

import lombok.extern.slf4j.Slf4j;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.util.*;

@Component
@Slf4j
public class ResumeParserUtil {

    private static final List<String> COMMON_SKILLS = Arrays.asList(
        "java", "python", "javascript", "typescript", "sql", "spring boot", 
        "react", "angular", "vue", "html", "css", "nodejs", "mongodb", 
        "postgresql", "mysql", "git", "docker", "kubernetes", "aws", "azure", 
        "gcp", "microservices", "rest api", "graphql", "junit", "maven", 
        "gradle", "linux", "windows", "jenkins", "gitlab"
    );

    public String extractTextFromPDF(String filePath) throws IOException {
        try (PDDocument document = PDDocument.load(new File(filePath))) {
            PDFTextStripper stripper = new PDFTextStripper();
            return stripper.getText(document);
        }
    }

    public Set<String> extractSkills(String resumeText) {
        Set<String> foundSkills = new HashSet<>();
        String lowerText = resumeText.toLowerCase();

        for (String skill : COMMON_SKILLS) {
            if (lowerText.contains(skill.toLowerCase())) {
                foundSkills.add(skill);
            }
        }

        return foundSkills;
    }

    public double calculateSkillMatch(Set<String> resumeSkills, Set<String> requiredSkills) {
        if (requiredSkills.isEmpty()) {
            return 100.0;
        }

        long matchedSkills = requiredSkills.stream()
                .filter(skill -> resumeSkills.stream()
                        .anyMatch(resumeSkill -> resumeSkill.equalsIgnoreCase(skill)))
                .count();

        return (matchedSkills / (double) requiredSkills.size()) * 100;
    }
}
