package dao;

import model.JobApp;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository("jobapprealDao")
public class JobapprealDao implements JobappDao {

    private final Map<UUID, JobApp> JobappDao;

    public JobapprealDao() { // ✅ pa pran Map deyo
        this.JobappDao = new HashMap<>();
    }

    @Override
    public int insertNewJobApp(String companyName, String jobTitle,
                               String jobType, String status) {
        UUID id = UUID.randomUUID(); // ✅ jenere UUID ladan
        JobApp app = new JobApp(id, companyName, jobTitle, jobType,
                status, java.time.LocalDateTime.now());
        JobappDao.put(id, app); // ✅ bon siyati
        return 1;
    }

    @Override
    public int gettotalJobAppCount() {
        return JobappDao.size(); // ✅ konte tout
    }

    @Override
    public int selectJobAppCountByStatus(String status) {
        int count = 0;
        for (JobApp app : JobappDao.values()) {
            if (app.getStatus().equalsIgnoreCase(status)) {
                count++;
            }
        }
        return count; // ✅ konte pa status
    }

    @Override
    public int updateJobAppStatus(int id, String newStatus) {
        JobApp app = JobappDao.get(id);
        if (app == null) return 0; // ✅ pa jwenn
        JobApp updated = new JobApp(
                app.getId(), app.getCompanyName(), app.getJobTitle(),
                app.getJobType(), newStatus, app.getAppliedDate()
        );
        JobappDao.put(app.getId(), updated); // ✅ ranplase ak nouvo status
        return 1;
    }

    @Override
    public int getrejectedJobAppCount() {
        int count = 0;
        for (JobApp app : JobappDao.values()) {
            if (app.getStatus().equalsIgnoreCase("REJECTED")) {
                count++;
            }
        }
        return count; // ✅ konte rejected sèlman
    }


    @Override
    public int getjobbycompanyName(String companyName) {
        int count = 0;
        for (JobApp app : JobappDao.values()) {
            if (app.getCompanyName().equalsIgnoreCase(companyName)) {
                count++;
            }
        }
        return count;
    }

    @Override
    public int getaceptedJobAppinterviewCount() {
        int count = 0;
        for (JobApp app : JobappDao.values()) {
            if (app.getStatus().equalsIgnoreCase("ACCEPTED")) {
                count++;
            }
        }
        return count;
    }
}