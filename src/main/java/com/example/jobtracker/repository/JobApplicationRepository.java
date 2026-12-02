package com.example.jobtracker.repository;

import com.example.jobtracker.model.JobApplication;
import com.example.jobtracker.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JobApplicationRepository
        extends JpaRepository<JobApplication, Integer> {

    List<JobApplication> findByCompanyIgnoreCase(String company);

    List<JobApplication> findByPositionIgnoreCase(String position);

    List<JobApplication> findByUser(User user);

    Optional<JobApplication> findByIdAndUser(int id, User user);

    List<JobApplication> findByCompanyIgnoreCaseAndUser(
            String company, User user);

    List<JobApplication> findByPositionIgnoreCaseAndUser(
            String position, User user);

    Page<JobApplication> findByUser(
            User user, Pageable pageable);

}

