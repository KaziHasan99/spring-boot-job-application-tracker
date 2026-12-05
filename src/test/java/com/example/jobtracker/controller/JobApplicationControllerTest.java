package com.example.jobtracker.controller;

import com.example.jobtracker.model.JobApplication;
import com.example.jobtracker.service.JobApplicationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@ExtendWith(MockitoExtension.class)
public class JobApplicationControllerTest {

    @Mock
    private JobApplicationService jobApplicationService;

    @InjectMocks
    private JobApplicationController jobApplicationController;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(jobApplicationController)
                .build();
    }

    @Test
    void testGetApplicationByIdSuccessfully() throws Exception {

        JobApplication job = new JobApplication(
                1, "Google", "Software Engineer");

        when(jobApplicationService.getApplicationById(1))
                .thenReturn(job);

        mockMvc.perform(get("/applications/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.company").value("Google"))
                .andExpect(jsonPath("$.position").value("Software Engineer"));

        verify(jobApplicationService).getApplicationById(1);
    }

    @Test
    void testGetApplicationByIdNotFound() throws Exception {

        when(jobApplicationService.getApplicationById(99))
                .thenReturn(null);

        mockMvc.perform(get("/applications/99"))
                .andExpect(status().isNotFound());

        verify(jobApplicationService).getApplicationById(99);
    }
}
