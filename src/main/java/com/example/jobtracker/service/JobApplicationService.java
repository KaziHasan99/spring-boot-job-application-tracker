package com.example.jobtracker.service;

import com.example.jobtracker.dto.JobApplicationResponse;
import com.example.jobtracker.model.JobApplication;
import com.example.jobtracker.model.User;
import com.example.jobtracker.repository.JobApplicationRepository;
import com.example.jobtracker.repository.UserRepository;
import jakarta.persistence.criteria.CriteriaBuilder;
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

        return jobApplicationRepository.findAll();
    }

    public JobApplication getApplicationById(int id) {

        return jobApplicationRepository.findById(id).orElse(null);
    }

    public boolean addApplication(JobApplication job) {

        jobApplicationRepository.save(job);
        return true;
    }

    public boolean updateApplication(int id, JobApplication updatedJob) {

        JobApplication existingJob = jobApplicationRepository.findById(id).orElse(null);

            if (existingJob == null) {
                return false;
            }

            existingJob.setCompany(updatedJob.getCompany());
            existingJob.setPosition(updatedJob.getPosition());
            jobApplicationRepository.save(existingJob);

        return true;
    }

    public boolean deleteApplication(int id) {

        boolean existingJob = jobApplicationRepository.existsById(id);

        if (!existingJob) {
            return false;
        }

        jobApplicationRepository.deleteById(id);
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

        return jobApplicationRepository.findByCompanyIgnoreCase(company);
    }

    public List<JobApplication> getApplicationsByPosition(String position) {

        return jobApplicationRepository.findByPositionIgnoreCase(position);
    }

    public Page<JobApplication> getApplicationsPaginated(int page, int size, String sortBy, String direction) {

        Sort sort;

        if(direction.equalsIgnoreCase("desc")) {
            sort = Sort.by(sortBy).descending();
        }
        else {
            sort = Sort.by(sortBy).ascending();
        }

        Pageable pageable = PageRequest.of(page, size, sort);

        return jobApplicationRepository.findAll(pageable);
    }

    public User findUserById(int userId) {

        User user = userRepository.findById(userId).orElse(null);

        return user;
    }

    public JobApplication assignUserToApplication (int applicationId, int userId) {

        JobApplication application = jobApplicationRepository.findById(applicationId).orElse(null);

        User user = findUserById(userId);

        if (application == null || user == null) {
            return null;
        }

        application.setUser(user);

        return jobApplicationRepository.save(application);

    }
}
