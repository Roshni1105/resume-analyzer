package com.project.resume.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ResumeServiceImpl implements ResumeService {

    @Override
    public String calculateScore(MultipartFile file) {

        try {
            String content = new String(file.getBytes());

            return "✅ Resume Score: 8/10\n\n" +
                    "Skills: Java, Spring Boot\n" +
                    "Suggestions:\n" +
                    "- Add more projects\n" +
                    "- Improve formatting";

        } catch (Exception e) {
            e.printStackTrace();
            return "❌ Error processing file";
        }
    }
}