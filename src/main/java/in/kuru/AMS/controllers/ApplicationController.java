package in.kuru.AMS.controllers;

import in.kuru.AMS.entities.Application;
import in.kuru.AMS.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController
{
    @Autowired
    private ApplicationService applicationService;

    @PostMapping("/{applicantId}")
    public Application saveApplication(@PathVariable Long applicantId, @RequestBody Application application){
        return applicationService.saveApplication(applicantId, application);
    }
}
