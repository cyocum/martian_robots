package cyocum.maritian_robots;

import cyocum.martian_robots.models.CardinalDirection;
import cyocum.martian_robots.models.Instruction;
import cyocum.martian_robots.models.Robot;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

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

        robot.executeTurn(Instruction.LEFT);
        assertEquals("(1, 1, 0, 1, WEST)", robot.toString());
    }

    @Test
    void turnRobotLeftFromSouth() {
        Robot robot = new Robot(1, 1, CardinalDirection.SOUTH);

        robot.executeTurn(Instruction.LEFT);

        assertEquals("(1, 1, 2, 2, EAST)", robot.toString());
    }

    @Test
    void turnRobotLeftFromEast() {
        Robot robot = new Robot(1, 1, CardinalDirection.EAST);

        robot.executeTurn(Instruction.LEFT);

        assertEquals("(1, 1, 1, 2, NORTH)", robot.toString());
    }

    @Test
    void turnRobotLeftFromWest() {
        Robot robot = new Robot(1, 1, CardinalDirection.WEST);

        robot.executeTurn(Instruction.LEFT);

        assertEquals("(1, 1, 1, 0, SOUTH)", robot.toString());
    }

    @Test
    void turnRobotRightFromNorth() {
        Robot robot = new Robot(1, 1, CardinalDirection.NORTH);

        robot.executeTurn(Instruction.RIGHT);

        assertEquals("(1, 1, 2, 1, EAST)", robot.toString());
    }

    @Test
    void turnRobotRightFromSouth() {
        Robot robot = new Robot(1, 1, CardinalDirection.SOUTH);

        robot.executeTurn(Instruction.RIGHT);

        assertEquals("(1, 1, 0, 1, WEST)", robot.toString());
    }

    @Test
    void turnRobotRightFromEast() {
        Robot robot = new Robot(1, 1, CardinalDirection.EAST);

        robot.executeTurn(Instruction.RIGHT);

        assertEquals("(1, 1, 1, 0, SOUTH)", robot.toString());
    }
}
