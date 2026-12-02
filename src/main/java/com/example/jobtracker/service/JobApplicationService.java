package com.example.jobtracker.service;

import com.example.jobtracker.dto.JobApplicationRequest;
import com.example.jobtracker.dto.JobApplicationResponse;
import com.example.jobtracker.model.JobApplication;
import com.example.jobtracker.model.User;
import com.example.jobtracker.repository.JobApplicationRepository;
import com.example.jobtracker.repository.UserRepository;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;

@Service
public class JobApplicationService {

    private final JobApplicationRepository jobApplicationRepository;

    private final UserRepository userRepository;

    public JobApplicationService(JobApplicationRepository jobApplicationRepository, UserRepository userRepository) {

        this.jobApplicationRepository = jobApplicationRepository;
        this.userRepository = userRepository;

    }

    public List<JobApplication> getAllApplications() {

        User user = getCurrentUser();

        return jobApplicationRepository.findByUser(user);
    }

    public JobApplication getApplicationById(int id) {

        User user = getCurrentUser();

        return jobApplicationRepository.findByIdAndUser(id, user).orElse(null);
    }

    public boolean addApplication(JobApplication job) {

        User user = getCurrentUser();
        job.setId(0);
        job.setUser(user);
        jobApplicationRepository.save(job);
        return true;
    }

    public boolean updateApplication(int id, JobApplicationRequest updatedJob) {

        JobApplication existingJob = getApplicationById(id);

            if (existingJob == null) {
                return false;
            }

            existingJob.setCompany(updatedJob.getCompany());
            existingJob.setPosition(updatedJob.getPosition());
            jobApplicationRepository.save(existingJob);

        return true;
    }

    public boolean deleteApplication(int id) {

        JobApplication existingJob = getApplicationById(id);

        if (existingJob == null) {
            return false;
        }

        jobApplicationRepository.delete(existingJob);
        return true;
    }

    public static JobApplicationResponse
    convertToResponse(JobApplication application) {

        Integer userId = null;

        if(application.getUser() != null) {
            userId = application.getUser().getId();
        }

        JobApplicationResponse response = new JobApplicationResponse(
                application.getId(),
                application.getCompany(),
                application.getPosition(),
                userId
        );

        return response;
    }

    public List<JobApplication> getApplicationsByCompany(String company) {

        User user = getCurrentUser();

        return jobApplicationRepository.findByCompanyIgnoreCaseAndUser(company, user);
    }

    public List<JobApplication> getApplicationsByPosition(String position) {

        User user = getCurrentUser();

        return jobApplicationRepository.findByPositionIgnoreCaseAndUser(position, user);
    }

    public Page<JobApplication> getApplicationsPaginated(int page, int size, String sortBy, String direction) {

        Sort sort;

        User user = getCurrentUser();

        if(direction.equalsIgnoreCase("desc")) {
            sort = Sort.by(sortBy).descending();
        }
        else {
            sort = Sort.by(sortBy).ascending();
        }

        Pageable pageable = PageRequest.of(page, size, sort);

        return jobApplicationRepository.findByUser(user, pageable);
    }

    private User getCurrentUser() {

        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        User user = userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return user;
    }
}
