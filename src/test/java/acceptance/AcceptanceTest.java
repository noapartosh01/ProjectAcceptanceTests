package acceptance;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

abstract class AcceptanceTest {
    protected ProjectBridge bridge;
    @BeforeEach void setUp() { bridge = BridgeFactory.create(); bridge.reset(); }
    @AfterEach void tearDown() { if (bridge != null) bridge.reset(); }
}
