package in.kuru.AMS.controllers;

import in.kuru.AMS.entities.Applicant;
import in.kuru.AMS.entities.Application;
import in.kuru.AMS.entities.Job;
import in.kuru.AMS.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController
{
    @Autowired
    private JobService jobService;

    @PostMapping
    public Job createJob(@RequestBody Job job){
        return jobService.createJob(job);
    }

    @GetMapping
    public ResponseEntity<List<Job>> getAllJobs(){
        return ResponseEntity.ok(jobService.getAllJobs());
    }

    @GetMapping("/{jobId}")
    public Job getJobById(@PathVariable Long jobId){
        return jobService.getJobById(jobId);
    }

    @PostMapping("/addJobToApplicant")
    public ResponseEntity<Applicant> addJobToApplicant(@RequestParam Long applicantId, @RequestParam Long jobId){
        Applicant updatedApplicant= jobService.addJobToApplicant(applicantId, jobId);
        return ResponseEntity.ok(updatedApplicant);
    }
}
