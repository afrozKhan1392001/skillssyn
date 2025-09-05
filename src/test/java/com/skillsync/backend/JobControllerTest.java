package com.skillsync.backend;

import com.skillsync.backend.controller.JobController;
import com.skillsync.backend.model.Job;
import com.skillsync.backend.service.JobService;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class JobControllerTest {

    @Test
    void testGetAllJobs() {
        JobService jobService = mock(JobService.class);
        JobController jobController = new JobController(jobService);

        Job job = new Job();
        job.setTitle("Software Engineer");

        when(jobService.getAllJobs()).thenReturn(List.of(job));

        ResponseEntity<List<Job>> response = jobController.getAllJobs();

        assertEquals(1, response.getBody().size());
        assertEquals("Software Engineer", response.getBody().get(0).getTitle());
    }
}