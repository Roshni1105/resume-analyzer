package com.project.resume.controller;

import com.project.resume.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

//@Controller
public class ResumeController {

    @Autowired
    private ResumeService resumeService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/upload")
    public String uploadFile(@RequestParam("file") MultipartFile file, Model model) {

        if (file.isEmpty()) {
            model.addAttribute("result", "❌ Please upload a file!");
            return "index";
        }

        String result = resumeService.calculateScore(file);

        model.addAttribute("result", result);

        return "index";
    }
}