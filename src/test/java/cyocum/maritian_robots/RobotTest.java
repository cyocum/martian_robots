package cyocum.maritian_robots;

import cyocum.martian_robots.models.CardinalDirection;
import cyocum.martian_robots.models.Instruction;
import cyocum.martian_robots.models.Robot;
import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

    /*               N
               (50x, 50y)
   y   (0x, 2y)  (1x, 2y) (2x, 2y)
W  y   (0x, 1y)  (1x, 1y) (2x, 1y)  E
   y   (0x, 0y)  (1x, 0y) (2x, 0y)
  )
      x      x
                  S

 */

public class RobotTest {

    @Test
    void turnRobotLeftFromNorth() {
        Robot robot = new Robot(1, 1, CardinalDirection.NORTH);

        robot.executeInstruction(Instruction.LEFT, Collections.emptyList());
        assertEquals("(1, 1, 0, 1, W)", robot.toDebugString());
    }

    @Test
    void turnRobotLeftFromSouth() {
        Robot robot = new Robot(1, 1, CardinalDirection.SOUTH);

        robot.executeInstruction(Instruction.LEFT, Collections.emptyList());

        assertEquals("(1, 1, 2, 2, E)", robot.toDebugString());
    }

    @Test
    void turnRobotLeftFromEast() {
        Robot robot = new Robot(1, 1, CardinalDirection.EAST);

        robot.executeInstruction(Instruction.LEFT, Collections.emptyList());

        assertEquals("(1, 1, 1, 2, N)", robot.toDebugString());
    }

    @Test
    void turnRobotLeftFromWest() {
        Robot robot = new Robot(1, 1, CardinalDirection.WEST);

        robot.executeInstruction(Instruction.LEFT, Collections.emptyList());

        assertEquals("(1, 1, 1, 0, S)", robot.toDebugString());
    }

    @Test
    void turnRobotRightFromNorth() {
        Robot robot = new Robot(1, 1, CardinalDirection.NORTH);

        robot.executeInstruction(Instruction.RIGHT, Collections.emptyList());

        assertEquals("(1, 1, 2, 1, E)", robot.toDebugString());
    }

    @Test
    void turnRobotRightFromSouth() {
        Robot robot = new Robot(1, 1, CardinalDirection.SOUTH);

        robot.executeInstruction(Instruction.RIGHT, Collections.emptyList());

        assertEquals("(1, 1, 0, 1, W)", robot.toDebugString());
    }

    @Test
    void turnRobotRightFromEast() {
        Robot robot = new Robot(1, 1, CardinalDirection.EAST);

        robot.executeInstruction(Instruction.RIGHT, Collections.emptyList());

        assertEquals("(1, 1, 1, 0, S)", robot.toDebugString());
    }

    @Test
    void moveRobotForwardToNorth() {
        Robot robot = new Robot(1, 1, CardinalDirection.NORTH);

        robot.executeInstruction(Instruction.FORWARD, Collections.emptyList());

        assertEquals("(1, 2, 1, 3, N)", robot.toDebugString());
    }

    @Test
    void moveRobotForwardToSouth() {
        Robot robot = new Robot(1, 1, CardinalDirection.SOUTH);

        robot.executeInstruction(Instruction.FORWARD, Collections.emptyList());

        assertEquals("(1, 0, 1, -1, S)", robot.toDebugString());
    }

    @Test
    void moveRobotForwardToEast() {
        Robot robot = new Robot(1, 1, CardinalDirection.EAST);

        robot.executeInstruction(Instruction.FORWARD, Collections.emptyList());

        assertEquals("(2, 1, 3, 1, E)", robot.toDebugString());
    }

    @Test
    void moveRobotForwardToWest() {
        Robot robot = new Robot(1, 1, CardinalDirection.WEST);

        robot.executeInstruction(Instruction.FORWARD, Collections.emptyList());

        assertEquals("(0, 1, -1, 1, W)", robot.toDebugString());
    }

    @Test
    void robotIsLost() {
        Robot robot = new Robot(5, 5, CardinalDirection.NORTH);
        assertTrue(robot.isLost(2, 2));
    }

    @Test
    void robotIsLostNegativeX() {
        Robot robot = new Robot(-1, 5, CardinalDirection.NORTH);
        assertTrue(robot.isLost(5, 5));
    }

    @Test
    void robotIsLostNegativeY() {
        Robot robot = new Robot(1, -5, CardinalDirection.NORTH);
        assertTrue(robot.isLost(5, 5));
    }
}
