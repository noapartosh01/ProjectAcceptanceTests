package acceptance;

import java.util.List;

// Temporary scripted responses for the selected test scenarios, not a real system.
public class ProjectBridgeStub implements ProjectBridge {
    private boolean added;
    private List<String> students = List.of();
    private int supervisorCount = 3;
    public void reset() { added = false; students = List.of(); supervisorCount = 3; }
    public Result addProject(Proposal p) {
        if ("noa123".equals(p.email())) return new Result(false, null, null);
        if ("noa@example.com".equals(p.email()) && "מערכת להזמנת חדרי לימוד".equals(p.title())) {
            added = true;
            return new Result(true, "P206", null);
        }
        throw new UnsupportedOperationException("Scenario not scripted");
    }
    public boolean proposalExists(String title) { return added && "מערכת להזמנת חדרי לימוד".equals(title); }
    public String projectStatus(String code) {
        if ("P206".equals(code) && added) return "IN_REVIEW";
        if ("P205".equals(code)) return "APPROVED";
        return null;
    }
    public Result registerProject(String projectCode, List<String> ids, String supervisor) {
        if (!"P205".equals(projectCode) || !"פרופסור כהן".equals(supervisor))
            throw new UnsupportedOperationException("Scenario not scripted");
        if (ids.equals(List.of("111111118", "111111118")))
            return new Result(false, null, "לא ניתן לרשום את אותו משתתף פעמיים");
        if (ids.equals(List.of("111111118", "222222226"))) {
            students = List.copyOf(ids); supervisorCount = 4;
            return new Result(true, "ACCESS205", null);
        }
        throw new UnsupportedOperationException("Scenario not scripted");
    }
    public List<String> registeredStudents(String projectCode) { return "P205".equals(projectCode) ? students : List.of(); }
    public int supervisorProjectCount(String supervisor) {
        if (!"פרופסור כהן".equals(supervisor)) throw new UnsupportedOperationException("Unknown supervisor");
        return supervisorCount;
    }
}
