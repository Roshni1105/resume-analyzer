package com.project.resume.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.resume.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}