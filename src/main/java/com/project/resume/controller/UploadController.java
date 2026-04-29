package com.project.resume.controller;

import com.project.resume.service.AIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Controller
public class UploadController {

    @Autowired
    private AIService aiService;

    @GetMapping("/")
    public String home() {
        return "index";  // IMPORTANT
    }

    @PostMapping("/upload")
    public String uploadFile(@RequestParam("file") MultipartFile file, Model model) {
        try {
            String content = new String(file.getBytes());
            String result = aiService.analyze(content);
            model.addAttribute("result", result);
        } catch (IOException e) {
            model.addAttribute("result", "Error processing file");
        }

        return "result";
    }
}