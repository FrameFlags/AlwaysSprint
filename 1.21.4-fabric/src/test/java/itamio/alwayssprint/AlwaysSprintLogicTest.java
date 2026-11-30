package itamio.alwayssprint;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AlwaysSprintLogicTest {
    @Test void movingByVelocity() {
        assertTrue(AlwaysSprintLogic.isMoving(0, 0, 0.5, 0));
        assertFalse(AlwaysSprintLogic.isMoving(0, 0, 0, 0));
    }

    @Test void movingByPosition() {
        assertTrue(AlwaysSprintLogic.isMoving(0.1, 0, 0, 0));
        assertFalse(AlwaysSprintLogic.isMoving(0.0001, 0, 0, 0));
    }

    @Test void respectsVanillaGate() {
        assertTrue(AlwaysSprintLogic.shouldSprint(true, true));
        assertFalse(AlwaysSprintLogic.shouldSprint(true, false));
        assertFalse(AlwaysSprintLogic.shouldSprint(false, true));
    }
}
