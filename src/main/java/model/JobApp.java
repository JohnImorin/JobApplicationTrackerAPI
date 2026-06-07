package model;

import java.util.UUID;
import java.time.LocalDateTime;
public class JobApp {

    private final UUID id;
    private final String companyName;
    private final String jobTitle;
    private final String jobType;
    private final String status;
    private final LocalDateTime appliedDate;

    public JobApp(UUID id, String companyName, String jobTitle, String jobType, String status, LocalDateTime appliedDate) {
        this.id = id;
        this.companyName = companyName;
        this.jobTitle = jobTitle;
        this.jobType = jobType;
        this.status = status;
        this.appliedDate = appliedDate;
    }
    public UUID getId() {
        return id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getJobType() {
        return jobType;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getAppliedDate() {
        return appliedDate;
    }
}
