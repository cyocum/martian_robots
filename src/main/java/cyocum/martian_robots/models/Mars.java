package cyocum.martian_robots.models;

import cyocum.martian_robots.models.Robot;
import cyocum.martian_robots.models.CardinalDirection;

import java.util.*;
import java.util.stream.Collectors;

/*               N
               (50x, 50y)
   y   (0x, 2y)  (1x, 2y) (2x, 2y)
W  y   (0x, 1y)  (1x, 1y) (2x, 2y)  E
   y   (0x, 0y)  (1x, 0y) (1x, 1y)
  )
      x      x
                  S

 */

public class Mars {
    Integer x_bound;
    Integer y_bound;

    Robot current_robot;

    List<AbstractMap.SimpleImmutableEntry<Integer, Integer>> smells;

    public Mars(Integer x_bound, Integer y_bound) {
        this.x_bound = x_bound;
        this.y_bound = y_bound;

        this.smells = new ArrayList<>();
    }

    public void placeRobot(Integer robot_curr_x, Integer robot_curr_y, Character robot_cardinal_direction) {
        this.current_robot = new Robot(robot_curr_x, robot_curr_y, CardinalDirection.fromChar(robot_cardinal_direction));
    }

    public void placeRobot(Robot new_robot) {
        this.current_robot = new_robot;
    }

    public String executeInstructions(String str_instructions) {
        if(str_instructions == null || current_robot == null) {
            return "";
        }

        List<String> single_instruction = Arrays.asList(str_instructions.split(""));

        Deque<Instruction> instructions = single_instruction
                .stream()
                .map(Instruction::fromString)
                .collect(Collectors.toCollection(ArrayDeque::new));

        while(!instructions.isEmpty()) {
            Instruction curr_instruction = instructions.pop();

            this.current_robot.executeInstruction(curr_instruction, smells);

            if(current_robot.isLost(this.x_bound, this.y_bound)) {
                smells.add(current_robot.lastKnownPosition());
                return current_robot.toString() + " L";
            }
        }

        return current_robot.toString();
    }
}
