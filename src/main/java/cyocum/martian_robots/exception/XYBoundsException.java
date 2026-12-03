package cyocum.martian_robots.exception;

public class XYBoundsException extends RuntimeException {

    public XYBoundsException(Integer x, Integer y) {
        super(String.format("X: %d or Y: %d is greater than 50. Mars is too big!", x, y));
    }
}
