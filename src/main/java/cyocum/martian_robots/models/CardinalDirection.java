package cyocum.martian_robots.models;

public enum CardinalDirection {
    NORTH('N'),
    SOUTH('S'),
    EAST('E'),
    WEST('W');

    private final Character code;

    CardinalDirection(Character c) {
        this.code = c;
    }

    public static CardinalDirection fromChar(Character c) {
        if(c == null) {
            throw new IllegalArgumentException("Cardinal Direction character cannot be null");
        }

        return switch(c) {
            case 'N' -> NORTH;
            case 'S' -> SOUTH;
            case 'E' ->EAST;
            case 'W' -> WEST;
            default -> throw new IllegalArgumentException("Unknown direction: " + c);
        };
    }

    public String toString() {
        return String.valueOf(code);
    }
}
