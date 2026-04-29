package com.project.resume.service;

import org.springframework.stereotype.Service;

@Service
public class ResumeScoreService {

    public int calculateScore(String skills) {

        int score = 0;

        if(skills.contains("Java")) score += 20;
        if(skills.contains("Python")) score += 20;
        if(skills.contains("SQL")) score += 20;
        if(skills.contains("Machine Learning")) score += 20;
        if(skills.contains("Spring Boot")) score += 20;

        return score;
    }
}