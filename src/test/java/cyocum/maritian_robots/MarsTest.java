package cyocum.maritian_robots;

import cyocum.martian_robots.exception.XYBoundsException;
import cyocum.martian_robots.models.CardinalDirection;
import cyocum.martian_robots.models.Mars;
import cyocum.martian_robots.models.Robot;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

   /*               N
               (50x, 50y)
   y   (0x, 2y)  (1x, 2y) (2x, 2y)
W  y   (0x, 1y)  (1x, 1y) (2x, 1y)  E
   y   (0x, 0y)  (1x, 0y) (2x, 0y)
  )
      x      x
                  S

 */

public class MarsTest {

    @Test
    void marsTooBig() {
        assertThrows(XYBoundsException.class, () -> {
            Mars mars = new Mars(51, 51);
        });
    }

    @Test
    void tooManyInstructions() {
        Mars mars = new Mars(5, 5);
        Robot robot = new Robot(1, 1, CardinalDirection.NORTH);

        mars.placeRobot(robot);

        String outcome = mars.executeInstructions
                ("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF");

        assertEquals("More than 100 instructions. Bailing.", outcome);
    }

    @Test
    void NOOPInstruction() {
        Mars mars = new Mars(5, 5);
        Robot robot = new Robot(1, 1, CardinalDirection.NORTH);

        mars.placeRobot(robot);

        mars.executeInstructions("");

        assertFalse(robot.isLost(5, 5));
        assertEquals("(1, 1, 1, 2, N)", robot.toDebugString());
    }

    @Test
    void NullInstructions() {
        Mars mars = new Mars(5, 5);
        Robot robot = new Robot(1, 1, CardinalDirection.NORTH);

        mars.placeRobot(robot);

        mars.executeInstructions(null);

        assertFalse(robot.isLost(5, 5));
        assertEquals("(1, 1, 1, 2, N)", robot.toDebugString());
    }

    @Test
    void singleForwardInstruction() {
        Mars mars = new Mars(5, 5);
        Robot robot = new Robot(1, 1, CardinalDirection.NORTH);

        mars.placeRobot(robot);

        mars.executeInstructions("F");

        assertFalse(robot.isLost(5, 5));
        assertEquals("(1, 2, 1, 3, N)", robot.toDebugString());
    }

    @Test
    void singleRightInstruction() {
        Mars mars = new Mars(5, 5);
        Robot robot = new Robot(1, 1, CardinalDirection.NORTH);

        mars.placeRobot(robot);

        mars.executeInstructions("R");

        assertFalse(robot.isLost(5, 5));
        assertEquals("(1, 1, 2, 1, E)", robot.toDebugString());
    }

    @Test
    void singleLeftInstruction() {
        Mars mars = new Mars(5, 5);
        Robot robot = new Robot(1, 1, CardinalDirection.NORTH);

        mars.placeRobot(robot);

        mars.executeInstructions("L");

        assertFalse(robot.isLost(5, 5));
        assertEquals("(1, 1, 0, 1, W)", robot.toDebugString());
    }

    @Test
    void RLInstructions() {
        Mars mars = new Mars(5, 5);
        Robot robot = new Robot(1, 1, CardinalDirection.NORTH);

        mars.placeRobot(robot);

        mars.executeInstructions("RL");

        assertFalse(robot.isLost(5, 5));
        assertEquals("(1, 1, 1, 2, N)", robot.toDebugString());
    }

    @Test
    void LRInstructions() {
        Mars mars = new Mars(5, 5);
        Robot robot = new Robot(1, 1, CardinalDirection.NORTH);

        mars.placeRobot(robot);

        mars.executeInstructions("LR");

        assertFalse(robot.isLost(5, 5));
        assertEquals("(1, 1, 1, 2, N)", robot.toDebugString());
    }

    @Test
    void LRFInstructions() {
        Mars mars = new Mars(5, 5);
        Robot robot = new Robot(1, 1, CardinalDirection.NORTH);

        mars.placeRobot(robot);

        mars.executeInstructions("LRF");

        assertFalse(robot.isLost(5, 5));
        assertEquals("(1, 2, 1, 3, N)", robot.toDebugString());
    }

    @Test
    void getLostLittleRobot() {
        Mars mars = new Mars(2, 2);
        Robot robot = new Robot(1, 1, CardinalDirection.NORTH);

        mars.placeRobot(robot);

        mars.executeInstructions("LLFF");

        assertTrue(robot.isLost(2, 2));
        assertEquals("(1, -1, 1, -2, S)", robot.toDebugString());
      }

      @Test
      void moreThanOneRobotAndFirstOneGetsLost() {
          Mars mars = new Mars(2, 2);
          Robot robot1 = new Robot(1, 1, CardinalDirection.NORTH);

          mars.placeRobot(robot1);
          mars.executeInstructions("FF");

          assertTrue(robot1.isLost(2, 2));
          assertEquals("(1, 3, 1, 4, N)", robot1.toDebugString());

          Robot robot2 = new Robot(1, 0, CardinalDirection.NORTH);
          mars.placeRobot(robot2);

          mars.executeInstructions("FF");
          assertFalse(robot2.isLost(2, 2));
          assertEquals("(1, 2, 1, 3, N)", robot2.toDebugString());
    }
}
