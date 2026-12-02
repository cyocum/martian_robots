package cyocum.martian_robots.models;

public enum CardinalDirection {
    NORTH,
    SOUTH,
    EAST,
    WEST;

    public static CardinalDirection fromChar(Character c) {
        switch(c) {
            case 'N' -> {
                return CardinalDirection.NORTH;
            }
            case 'S' -> {
                return CardinalDirection.SOUTH;
            }
            case 'E' -> {
                return CardinalDirection.EAST;
            }
            case 'W' -> {
                return CardinalDirection.WEST;
            }
        }

        return CardinalDirection.NORTH;
    }
}
