package cyocum.martian_robots.models;

public enum Instruction {
    LEFT,
    RIGHT,
    FORWARD,
    NOOP;

    public static Instruction fromString(String c) {
        switch(c) {
            case "R" -> {
                return Instruction.RIGHT;
            }
            case "L" -> {
                return Instruction.LEFT;
            }
            case "F" -> {
                return Instruction.FORWARD;
            }
        }

        return Instruction.NOOP;
    }
}
