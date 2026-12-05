package com.example.jobtracker.service;

import com.example.jobtracker.dto.JobApplicationRequest;
import com.example.jobtracker.model.JobApplication;
import com.example.jobtracker.model.User;
import com.example.jobtracker.repository.JobApplicationRepository;
import com.example.jobtracker.repository.UserRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.verification.VerificationMode;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class JobApplicationServiceTest {

    @Mock
    private JobApplicationRepository jobApplicationRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private JobApplicationService jobApplicationService;

    @BeforeEach
    void setUp() {

        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(
                        "john@gmail.com", null, List.of())
                );
    }

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void testGetAllApplications() {

        User user = new User();
        user.setId(1);
        user.setEmail("john@gmail.com");

        JobApplication job1 = new JobApplication(
                1, "Google", "Software Engineer");

        JobApplication job2 = new JobApplication(
                2, "Amazon", "Java Developer");

        job1.setUser(user);
        job2.setUser(user);

        when(userRepository.findByEmail("john@gmail.com"))
                .thenReturn(Optional.of(user));

        when(jobApplicationRepository.findByUser(user))
                .thenReturn((List.of(job1, job2)));

        List<JobApplication> result = jobApplicationService.getAllApplications();

        assertEquals(2, result.size());
        assertEquals("Google", result.get(0).getCompany());
        assertEquals("Amazon", result.get(1).getCompany());

        verify(jobApplicationRepository).findByUser(user);
    }

    @Test
    void testUpdateApplicationSuccessfully() {

        User user = new User();
        user.setId(1);
        user.setEmail("john@gmail.com");

        JobApplication existingJob = new JobApplication(
                1, "Google", "Software Engineer");

        existingJob.setUser(user);

        JobApplicationRequest request = new JobApplicationRequest();
        request.setCompany("Amazon");
        request.setPosition("Backend Developer");

        when(userRepository.findByEmail("john@gmail.com"))
                .thenReturn(Optional.of(user));

        when(jobApplicationRepository.findByIdAndUser(1, user))
                .thenReturn(Optional.of(existingJob));

        boolean result = jobApplicationService.updateApplication(1, request);

        assertTrue(result);
        assertEquals("Amazon", existingJob.getCompany());
        assertEquals("Backend Developer", existingJob.getPosition());

        verify(jobApplicationRepository).save(existingJob);
    }

    @Test
    void testUpdateApplicationNotFound() {

        User user = new User();
        user.setId(1);
        user.setEmail("john@gmail.com");

        JobApplicationRequest request = new JobApplicationRequest();
        request.setCompany("Amazon");
        request.setPosition("Backend Developer");

        when(userRepository.findByEmail("john@gmail.com"))
                .thenReturn(Optional.of(user));

        when(jobApplicationRepository.findByIdAndUser(1, user))
                .thenReturn(Optional.empty());

        boolean result = jobApplicationService.updateApplication(1, request);

        assertFalse(result);

        verify(jobApplicationRepository, never())
                .save(any(JobApplication.class));
    }
}
