package acceptance;

import java.util.List;

public interface ProjectBridge {
    record Proposal(String title, String description, int hours, String firstName,
                    String lastName, String email, String phone, String organization) {}
    record Result(boolean success, String code, String reason) {}
    void reset();
    Result addProject(Proposal proposal);
    boolean proposalExists(String title);
    String projectStatus(String code);
    Result registerProject(String projectCode, List<String> studentIds, String supervisor);
    List<String> registeredStudents(String projectCode);
    int supervisorProjectCount(String supervisor);
}
