package service;

import dao.JobappDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;


@Service
public class JobappService {


    private final JobappDao jobappDao;

    public JobappService(@Qualifier("jobapprealDao") JobappDao jobappDao) {
        this.jobappDao = jobappDao;
    }

    public int persistNewJobApp(String companyName, String jobTitle, String jobType, String status) {
        return jobappDao.insertNewJobApp(companyName, jobTitle, jobType, status);
    }

    public int gettotalJobAppCount() {
            return jobappDao.gettotalJobAppCount();
    }

    public int getJobAppCountByStatus(String status) {
        return jobappDao.selectJobAppCountByStatus(status);
    }

    public int updateJobAppStatus(int id, String newStatus) {
        return jobappDao.updateJobAppStatus(id, newStatus);
    }

    public int getrejectedJobAppCount() {
        return jobappDao.getrejectedJobAppCount();
    }

    public int getjobbycompanyName(String companyName) {
        return jobappDao.getjobbycompanyName(companyName);
    }

    public int getaceptedJobAppinterviewCount() {
        return jobappDao.getaceptedJobAppinterviewCount();
    }


}
