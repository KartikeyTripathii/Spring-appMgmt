package in.kuru.AMS.service;

import in.kuru.AMS.entities.Applicant;
import in.kuru.AMS.entities.Resume;
import in.kuru.AMS.repository.ApplicantRepository;
import in.kuru.AMS.repository.ResumeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ResumeService
{
    @Autowired
    private ResumeRepository resumeRepository;
    @Autowired
    private ApplicantRepository applicantRepository;

    public Resume addResume(Long applicantId, Resume resume){
        Optional<Applicant> checkApplicant= applicantRepository.findById(applicantId);
        if (checkApplicant.isPresent()){
            resume.setApplicant(checkApplicant.get());
            return resumeRepository.save(resume);
        }else{
            throw new RuntimeException("Application not found with id: "+applicantId);
        }
    }
}
