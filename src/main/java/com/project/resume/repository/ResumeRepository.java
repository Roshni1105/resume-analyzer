package com.project.resume.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.resume.entity.Resume;

public interface ResumeRepository extends JpaRepository<Resume, Long> {

}