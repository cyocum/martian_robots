package cyocum.martian_robots.runtime;

import cyocum.martian_robots.models.CardinalDirection;
import cyocum.martian_robots.models.Mars;
import cyocum.martian_robots.models.Robot;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Runtime {
    private final Mars mars;

    public Runtime(List<String> coords) {
        mars = new Mars(Integer.valueOf(coords.get(0)), Integer.valueOf(coords.get(1)));
    }

    public void executeSim(List<String> commands) {
        List<AbstractMap.SimpleImmutableEntry<Robot, String>> foo = this.parseCommands(commands);

        for(AbstractMap.SimpleImmutableEntry<Robot, String> entry : foo) {
            mars.placeRobot(entry.getKey());
            IO.println(mars.executeInstructions(entry.getValue()));
        }
    }

    public List<AbstractMap.SimpleImmutableEntry<Robot, String>> parseCommands(List<String> commands) {
        List<AbstractMap.SimpleImmutableEntry<Robot, String>> pairs = new ArrayList<>();

        while(!commands.isEmpty()) {
            String robot_place_coords = commands.get(0);
            String instructions = commands.get(1);

            List<String> robot_coords = Arrays.asList(robot_place_coords.split(" "));
            Integer x_coord = Integer.valueOf(robot_coords.get(0));
            Integer y_coord = Integer.valueOf(robot_coords.get(1));
            CardinalDirection card_direction = CardinalDirection.fromChar(robot_coords.get(2).charAt(0));

            AbstractMap.SimpleImmutableEntry<Robot, String> entry =
                    new AbstractMap.SimpleImmutableEntry<>(new Robot(x_coord, y_coord, card_direction), instructions);

            pairs.add(entry);

            commands.removeFirst();
            commands.removeFirst();
        }

        return pairs;
    }
}
