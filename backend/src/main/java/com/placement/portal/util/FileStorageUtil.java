package com.placement.portal.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Component
@Slf4j
public class FileStorageUtil {

    @Value("${file.upload-dir:./uploads}")
    private String uploadDir;

    private static final long MAX_FILE_SIZE = 10 * 1024 * 1024; // 10 MB
    private static final String[] ALLOWED_EXTENSIONS = {".pdf", ".doc", ".docx"};

    public String storeFile(MultipartFile file, String subfolder) {
        try {
            // Validate file
            validateFile(file);

            // Create upload directory
            Path uploadPath = Paths.get(uploadDir, subfolder);
            Files.createDirectories(uploadPath);

            // Generate unique filename
            String filename = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path filePath = uploadPath.resolve(filename);

            // Save file
            Files.write(filePath, file.getBytes());
            log.info("File stored successfully: {}", filePath);

            return filePath.toString();
        } catch (IOException ex) {
            log.error("Error storing file: {}", file.getOriginalFilename(), ex);
            throw new RuntimeException("File storage failed: " + ex.getMessage());
        }
    }

    public void deleteFile(String filePath) {
        try {
            Files.deleteIfExists(Paths.get(filePath));
            log.info("File deleted successfully: {}", filePath);
        } catch (IOException ex) {
            log.error("Error deleting file: {}", filePath, ex);
            throw new RuntimeException("File deletion failed: " + ex.getMessage());
        }
    }

    private void validateFile(MultipartFile file) {
        // Check file size
        if (file.getSize() > MAX_FILE_SIZE) {
            throw new RuntimeException("File size exceeds maximum limit of 10 MB");
        }

        // Check file extension
        String filename = file.getOriginalFilename();
        if (filename == null) {
            throw new RuntimeException("Invalid file");
        }

        boolean isAllowed = false;
        for (String ext : ALLOWED_EXTENSIONS) {
            if (filename.toLowerCase().endsWith(ext)) {
                isAllowed = true;
                break;
            }
        }

        if (!isAllowed) {
            throw new RuntimeException("Only PDF, DOC, and DOCX files are allowed");
        }
    }
}
