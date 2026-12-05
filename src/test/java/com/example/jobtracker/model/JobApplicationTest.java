package com.example.jobtracker.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class JobApplicationTest {

    @Test
    void testGetCompany() {
        JobApplication job = new JobApplication();
        job.setCompany("Google");

        assertEquals("Google", job.getCompany());
    }
}
