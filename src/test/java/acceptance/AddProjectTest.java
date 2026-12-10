package acceptance;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AddProjectTest extends AcceptanceTest {
    private static final String TITLE = "מערכת להזמנת חדרי לימוד";
    private ProjectBridge.Proposal proposal(String email) {
        return new ProjectBridge.Proposal(TITLE,
            "מערכת המאפשרת לסטודנטים להזמין חדרי לימוד פנויים במכללה",
            250, "נועה", "לוי", email, "0500000000", "מכללת ספיר");
    }
    @Test void testAddProjectSuccess() {
        assertFalse(bridge.proposalExists(TITLE));
        var result = bridge.addProject(proposal("noa@example.com"));
        assertTrue(result.success());
        assertNotNull(result.code());
        assertFalse(result.code().isBlank());
        assertTrue(bridge.proposalExists(TITLE));
        assertNotNull(bridge.projectStatus(result.code()));
    }
    @Test void testAddProjectInvalidEmail() {
        assertFalse(bridge.proposalExists(TITLE));
        var result = bridge.addProject(proposal("noa123"));
        assertFalse(result.success());
        assertNull(result.code());
        assertFalse(bridge.proposalExists(TITLE));
    }
}
