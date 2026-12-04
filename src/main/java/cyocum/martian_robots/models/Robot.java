package cyocum.martian_robots.models;

import java.util.AbstractMap;
import java.util.List;

public class Robot {
    private Integer curr_x;
    private Integer curr_y;

    private Integer facing_x;
    private Integer facing_y;

    private Integer previous_x;
    private Integer previous_y;

    private CardinalDirection current_cd;

    public Robot(Integer start_x, Integer start_y, CardinalDirection start_cd) {
        curr_x = start_x;
        curr_y = start_y;
        current_cd = start_cd;

        facing();
    }

    private void facing() {
        switch(current_cd) {
            case NORTH:
                facing_y = curr_y + 1;
                facing_x = Integer.valueOf(curr_x);
                break;
            case SOUTH:
                facing_y = curr_y - 1;
                facing_x = Integer.valueOf(curr_x);
                break;
            case EAST:
                facing_y = Integer.valueOf(curr_y);
                facing_x = curr_x + 1;
                break;
            case WEST:
                facing_y = Integer.valueOf(curr_y);
                facing_x = curr_x - 1;
                break;
        }
    }

    public void executeInstruction(Instruction i,List<AbstractMap.SimpleImmutableEntry<Integer, Integer>> smells) {
        switch(i) {
            case LEFT -> turnLeft();
            case RIGHT -> turnRight();
            case FORWARD -> {
                if(!this.sniff(smells)) {
                    moveForward();
                }
            }
            case NOOP -> {}
        }
    }

    /* if facing north:
Left is always facing x - 1
Right is always facing x + 1

        if facing south:
Left is always facing x + 1, y + 1
Right is always facing x - 1

        if facing east:
Left is y + 1
Right y - 1

        if facing west:
Left is y - 1
Right is y + 1
*/

    private void moveForward() {
        previous_x = Integer.valueOf(curr_x);
        previous_y = Integer.valueOf(curr_y);

        curr_x = Integer.valueOf(facing_x);
        curr_y = Integer.valueOf(facing_y);

        facing();
    }

    private void turnLeft() {
        switch(current_cd) {
            case NORTH -> {
                current_cd = CardinalDirection.WEST;
                facing_x = curr_x - 1;
                facing_y = Integer.valueOf(curr_y);
            }
            case SOUTH -> {
                current_cd = CardinalDirection.EAST;
                facing_x = curr_x + 1;
                facing_y = curr_y + 1;
            }
            case EAST -> {
                current_cd = CardinalDirection.NORTH;
                facing_x = Integer.valueOf(curr_x);
                facing_y = curr_y + 1;
            }
            case WEST -> {
                current_cd = CardinalDirection.SOUTH;
                facing_x = Integer.valueOf(curr_x);
                facing_y = curr_y - 1;
            }
        }
    }

    private void turnRight() {
        switch(current_cd) {
            case NORTH -> {
                current_cd = CardinalDirection.EAST;
                facing_x = curr_x + 1;
                facing_y = Integer.valueOf(curr_y);
            }
            case SOUTH -> {
                current_cd = CardinalDirection.WEST;
                facing_x = curr_x - 1;
                facing_y = Integer.valueOf(curr_y);
            }
            case EAST -> {
                current_cd = CardinalDirection.SOUTH;
                facing_x = Integer.valueOf(curr_x);
                facing_y = curr_y - 1;
            }
            case WEST -> {
                current_cd = CardinalDirection.NORTH;
                facing_x = Integer.valueOf(curr_x);
                facing_y = curr_y + 1;
            }
        }
    }

    public Boolean isLost(Integer x_bound, Integer y_bound) {
        return (curr_x < 0 || curr_y < 0) || (curr_x > x_bound || curr_y > y_bound);
    }

    public String toDebugString() {
        return String.format("(%d, %d, %d, %d, %s)", curr_x, curr_y, facing_x, facing_y, current_cd);
    }

    @Override
    public String toString() {
        return String.format("%d, %d, %s", curr_x, curr_y, current_cd);
    }

    public AbstractMap.SimpleImmutableEntry<Integer, Integer> lastKnownPosition() {
        return new AbstractMap.SimpleImmutableEntry<>(previous_x, previous_y);
    }

    public Boolean sniff(List<AbstractMap.SimpleImmutableEntry<Integer, Integer>> smells) {
        AbstractMap.SimpleImmutableEntry<Integer, Integer> curr_pair =
                new AbstractMap.SimpleImmutableEntry<>(this.curr_x, this.curr_y);

        return smells.contains(curr_pair);
    }
}
