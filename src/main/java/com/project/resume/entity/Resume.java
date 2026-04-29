package com.project.resume.entity;

import jakarta.persistence.*;

@Entity
@Table(name="resumes")
public class Resume {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;
    private String skills;

    public Resume(){}

    public Long getId(){ return id; }
    public void setId(Long id){ this.id=id; }

    public String getFileName(){ return fileName; }
    public void setFileName(String fileName){ this.fileName=fileName; }

    public String getSkills(){ return skills; }
    public void setSkills(String skills){ this.skills=skills; }
}