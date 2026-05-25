package in.kuru.AMS.controllers;

import in.kuru.AMS.entities.Applicant;
import in.kuru.AMS.service.ApplicantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applicants")
public class ApplicantController
{
    @Autowired
    private ApplicantService applicantService;

    @GetMapping
    public List<Applicant> getAllApplicants(){
        return applicantService.getAllApplicant();
    }

    @PostMapping
    public ResponseEntity saveApplicant(@RequestBody Applicant applicant){
        Applicant savedApplicant= applicantService.saveApplicant(applicant);
        return ResponseEntity.ok(savedApplicant);
    }

    @GetMapping("/page")
    public Iterable<Applicant> getApplicantsWithPaginaion(@RequestParam int page, @RequestParam int size){
        return applicantService.getApplicantsWithPaginaion(page, size);
    }

    @GetMapping("getByNameAndStatus")
    public List<Applicant> findByNameAndStatus(@RequestParam String name, @RequestParam String status){
        return applicantService.findByNameAndStatus(name, status);
    }

    @GetMapping("getByStatus")
    public List<Applicant> findStatus(@RequestParam String status){
        return applicantService.findByStatus(status);
    }

}
