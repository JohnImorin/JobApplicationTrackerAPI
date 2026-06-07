package controller;

import org.springframework.web.bind.annotation.*;
import service.JobappService;

@RestController
@RequestMapping("/jobapps")
public class JobappCobtroller {


    private final JobappService jobappService;

    public JobappCobtroller(JobappService jobappService) {
        this.jobappService = jobappService;
    }

    @PostMapping
    public String addJobApp(@RequestParam String companyName,
                            @RequestParam String jobTitle,
                            @RequestParam String jobType,
                            @RequestParam String status) {
        int result = jobappService.persistNewJobApp(companyName, jobTitle, jobType, status);
        if (result == 1) {
            return "Job application added successfully";
        }
        return "Failed to add job application";
    }

    @GetMapping("/total")
    public int getTotalJobApps() {
        return jobappService.gettotalJobAppCount();
    }

    @GetMapping("/status/{status}")
    public int getJobAppCountByStatus(@PathVariable String status) {
        return jobappService.getJobAppCountByStatus(status);
    }

    @PutMapping("/{id}/status")
    public String updateJobAppStatus(@PathVariable int id,
                                     @RequestParam String newStatus) {
        int result = jobappService.updateJobAppStatus(id, newStatus);

        if (result == 1) {
            return "Job application status updated successfully";
        }

        return "Job application not found";
    }

    @GetMapping("/rejected")
    public int getRejectedJobAppCount() {
        return jobappService.getrejectedJobAppCount();
    }

    @GetMapping("/company/{companyName}")
    public int getJobByCompanyName(@PathVariable String companyName) {
        return jobappService.getjobbycompanyName(companyName);
    }

    @GetMapping("/accepted/interview")
    public int getAcceptedJobAppInterviewCount() {
        return jobappService.getaceptedJobAppinterviewCount();
    }
}




