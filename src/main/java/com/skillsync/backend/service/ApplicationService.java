package com.skillsync.backend.service;


import com.skillsync.backend.model.Application;
import com.skillsync.backend.model.Job;
import com.skillsync.backend.model.User;
import com.skillsync.backend.repository.ApplicationRepository;
import com.skillsync.backend.repository.JobRepository;
import com.skillsync.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ApplicationService {

    private final ApplicationRepository appRepo;
    private final UserRepository userRepo;
    private final JobRepository jobRepo;

    public ApplicationService(ApplicationRepository appRepo, UserRepository userRepo, JobRepository jobRepo) {
        this.appRepo = appRepo;
        this.userRepo = userRepo;
        this.jobRepo = jobRepo;
    }

    public Application applyToJob(Long userId, Long jobId) {
        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Job job = jobRepo.findById(jobId).orElseThrow(() -> new RuntimeException("Job not found"));

        Application app = Application.builder()
                .user(user)
                .job(job)
                .appliedAt(LocalDateTime.now())
                .status("PENDING")
                .build();

        return appRepo.save(app);
    }

    public List<Application> getApplicationsByUser(Long userId) {
        return appRepo.findByUserId(userId);
    }

    public List<Application> getApplicationsByJob(Long jobId) {
        return appRepo.findByJobId(jobId);
    }
}