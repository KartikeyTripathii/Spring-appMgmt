package in.kuru.AMS.controllers;

import in.kuru.AMS.entities.Resume;
import in.kuru.AMS.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ResumeController
{
    @Autowired
    private ResumeService resumeService;

    @PostMapping("/{applicantId}/resume")
    private ResponseEntity addResume(@PathVariable Long applicantId, @RequestBody Resume resume){
        return ResponseEntity.ok(resumeService.addResume(applicantId,resume));
    }
}
