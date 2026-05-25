package in.kuru.AMS.service;

import in.kuru.AMS.entities.Applicant;
import in.kuru.AMS.entities.Application;
import in.kuru.AMS.entities.Job;
import in.kuru.AMS.repository.ApplicantRepository;
import in.kuru.AMS.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobService
{
    @Autowired
    private JobRepository jobRepository;
    @Autowired
    private ApplicantRepository applicantRepository;

    public Job createJob(Job job){
        return jobRepository.save(job);
    }

    public Applicant addJobApplicant(Long applicantId, Long jobId){
        Optional<Applicant> checkApplicant= applicantRepository.findById(applicantId);
        Optional<Job> checkJob= jobRepository.findById(jobId);
        if (checkApplicant.isPresent() && checkJob.isPresent()){
            Applicant applicant= checkApplicant.get();
            applicant.getJobs().add(checkJob.get());
            return applicant;
        }else{
            throw new RuntimeException("No such job or applicant found");
        }
    }

    public List<Job> getAllJobs(){
        return jobRepository.findAll();
    }

    public Job getJobById(Long jobId){
        Optional<Job> checkJob= jobRepository.findById(jobId);
        if (checkJob.isPresent()){
            return checkJob.get();
        }else {
            throw new RuntimeException("No such job present");
        }
    }

    public Applicant addJobToApplicant(Long applicantId, Long jobId){
        Optional<Applicant> checkApplicant= applicantRepository.findById(applicantId);
        Optional<Job> checkJob=jobRepository.findById(jobId);
        if (checkApplicant.isPresent() && checkJob.isPresent()){
            Applicant applicant= checkApplicant.get();
            applicant.getJobs().add(checkJob.get());
            return applicant;
        }else{
            throw new RuntimeException("either job or applicant isnt present");
        }
    }
}
