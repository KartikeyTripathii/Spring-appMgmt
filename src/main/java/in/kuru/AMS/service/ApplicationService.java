package in.kuru.AMS.service;

import in.kuru.AMS.entities.Applicant;
import in.kuru.AMS.entities.Application;
import in.kuru.AMS.repository.ApplicantRepository;
import in.kuru.AMS.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ApplicationService
{
    @Autowired
    private ApplicationRepository applicationRepository;
    @Autowired
    private ApplicantRepository applicantRepository;

    public Application saveApplication(Long applicantId, Application application){
        Optional<Applicant> checkApplicant= applicantRepository.findById(applicantId);
        if (checkApplicant.isPresent()) {
            Applicant applicant= checkApplicant.get();
            application.setApplicant(applicant);
            return applicationRepository.save(application);
        }else{
            throw new RuntimeException("no such applicant found with id: "+applicantId);
        }
    }
}
