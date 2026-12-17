package com.om.jobTracker.service;

import com.om.jobTracker.entity.Job;
import com.om.jobTracker.exception.ResourceNotFoundException;
import com.om.jobTracker.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    // Create Job
    public Job createJob(Job job) {
        return jobRepository.save(job);
    }

    // Get All Jobs
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    // Get Job By ID
    public Job getJobById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Job not found with id: " + id
                        )
                );
    }

    // Update Job
    public Job updateJob(Long id, Job updatedJob) {

        Job existingJob = getJobById(id);

        existingJob.setTitle(updatedJob.getTitle());
        existingJob.setDescription(updatedJob.getDescription());
        existingJob.setLocation(updatedJob.getLocation());
        existingJob.setJobType(updatedJob.getJobType());
        existingJob.setCompanyName(updatedJob.getCompanyName());
        existingJob.setSalary(updatedJob.getSalary());

        return jobRepository.save(existingJob);
    }
    // Delete Job
    public void deleteJob(Long id) {
        jobRepository.deleteById(id);
    }
}
