package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/applications")
public class ApplicationController {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private JobRepository jobRepository;

    
    @PostMapping("/{jobId}")
    public Application createApplication(
            @PathVariable Integer jobId,
            @RequestBody Application application) {

        Job job = jobRepository.findById(jobId).orElse(null);

        if (job != null) {

            application.setJob(job);

            return applicationRepository.save(application);
        }

        return null;
    }

   
    @GetMapping
    public List<Application> getAllApplications() {

        return applicationRepository.findAll();
    }

    // GET APPLICATION BY ID
    @GetMapping("/{id}")
    public Application getApplicationById(
            @PathVariable Integer id) {

        return applicationRepository
                .findById(id)
                .orElse(null);
    }

    // UPDATE APPLICATION
    @PutMapping("/{id}")
    public Application updateApplication(
            @PathVariable Integer id,
            @RequestBody Application updatedApplication) {

        Application application =
                applicationRepository.findById(id)
                        .orElse(null);

        if (application != null) {

            application.setApplicationDate(
                    updatedApplication.getApplicationDate());

            application.setStatus(
                    updatedApplication.getStatus());

            return applicationRepository.save(application);
        }

        return null;
    }


    @DeleteMapping("/{id}")
    public String deleteApplication(
            @PathVariable Integer id) {

        applicationRepository.deleteById(id);

        return "Application Deleted Successfully";
    }
}