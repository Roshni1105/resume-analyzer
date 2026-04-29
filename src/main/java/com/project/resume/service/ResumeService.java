package com.project.resume.service;

import org.springframework.web.multipart.MultipartFile;

public interface ResumeService {

    String calculateScore(MultipartFile file); // 👈 String return
}