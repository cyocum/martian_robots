package cyocum.martian_robots.models;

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
    private int[][] array;

    public Mars() {
        array = new int[50][50];
    }
}
