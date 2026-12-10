package acceptance;

import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RegisterProjectTest extends AcceptanceTest {

    private static final String PROJECT = "P205";
    private static final String SUPERVISOR = "פרופסור כהן";
    private static final String FIRST = "111111118";
    private static final String SECOND = "222222226";

    @Test
    void testRegisterProjectSuccess() {
        assertEquals("APPROVED", bridge.projectStatus(PROJECT));
        assertTrue(bridge.registeredStudents(PROJECT).isEmpty());
        assertEquals(3, bridge.supervisorProjectCount(SUPERVISOR));

        var result = bridge.registerProject(
                PROJECT, List.of(FIRST, SECOND), SUPERVISOR);

        assertTrue(result.success());
        assertNotNull(result.code());
        assertFalse(result.code().isBlank());
        assertTrue(bridge.registeredStudents(PROJECT)
                .containsAll(List.of(FIRST, SECOND)));
        assertEquals(2, bridge.registeredStudents(PROJECT).size());
        assertEquals(4, bridge.supervisorProjectCount(SUPERVISOR));
    }

    @Test
    void testRegisterProjectDuplicateId() {
        var result = bridge.registerProject(
                PROJECT, List.of(FIRST, FIRST), SUPERVISOR);

        assertFalse(result.success());
        assertNull(result.code());
        assertEquals("לא ניתן לרשום את אותו משתתף פעמיים", result.reason());

        assertTrue(bridge.registeredStudents(PROJECT).isEmpty());
        assertEquals(3, bridge.supervisorProjectCount(SUPERVISOR));
    }
}