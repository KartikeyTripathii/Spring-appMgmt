package in.kuru.AMS.service;

import in.kuru.AMS.entities.Applicant;
import in.kuru.AMS.entities.Application;
import in.kuru.AMS.entities.Resume;
import in.kuru.AMS.repository.ApplicantPagingAndSortingRepository;
import in.kuru.AMS.repository.ApplicantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicantService
{
    @Autowired
    private ApplicantRepository applicantRepository;
    @Autowired
    private ApplicantPagingAndSortingRepository applicantPagingAndSortingRepository;

    public List<Applicant> getAllApplicant(){
        return applicantRepository.findAll();
    }

    public Applicant saveApplicant(Applicant applicant){
        Resume resume=applicant.getResume();
        List<Application> applications= applicant.getApplications();
        if (resume!=null){
            resume.setApplicant(applicant);
        }
        if (applications!=null){
            for(Application application: applications){
                application.setApplicant(applicant);
            }
        }
        return applicantRepository.save(applicant);
    }

    public Iterable<Applicant> getApplicantsWithPaginaion(int page, int size)
    {
        return applicantPagingAndSortingRepository.findAll(PageRequest.of(page, size));
    }

    public List<Applicant> findByNameAndStatus(String name, String status){
        return applicantRepository.findByNameAndStatus(name, status);
    }

    public List<Applicant> findByStatus(String status){
        return applicantRepository.findByStatus(status);
    }
}
