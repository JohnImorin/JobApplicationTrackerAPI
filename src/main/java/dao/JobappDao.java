package dao;

public interface JobappDao {

   int insertNewJobApp(String companyName, String jobTitle, String jobType, String status);

    int gettotalJobAppCount();

    int selectJobAppCountByStatus(String status);

    int updateJobAppStatus(int id, String newStatus);

    int getrejectedJobAppCount();

    int getjobbycompanyName(String companyName);

    int getaceptedJobAppinterviewCount();



}
