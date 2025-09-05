package com.skillsync.backend.repository;


import com.skillsync.backend.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
    // You can add custom filters later, like findByLocation or findBySkills
}