package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/jobs")
public class JobController {

    @Autowired
    private JobRepository jobRepository;

    @PostMapping
    public Job createJob(@RequestBody Job job) {
        return jobRepository.save(job);
    }

    @GetMapping
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    @GetMapping("/{id}")
    public Job getJobById(@PathVariable Integer id) {
        return jobRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Job updateJob(@PathVariable Integer id,
                         @RequestBody Job updatedJob) {

        Job job = jobRepository.findById(id).orElse(null);

        if (job != null) {
            job.setRole(updatedJob.getRole());
            job.setPackageAmount(updatedJob.getPackageAmount());

            return jobRepository.save(job);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteJob(@PathVariable Integer id) {

        jobRepository.deleteById(id);

        return "Job Deleted Successfully";
    }
}
