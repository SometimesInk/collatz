package monk.collatz.math;

import java.util.ArrayList;
import java.util.List;

public class CollatzCalculator {
  private static final int MAX_ITERATIONS = 10000;

  private static int getNext(int current) {
    return current % 2 == 0 ? current / 2 : (3 * current) + 1;
  }

  public static List<Integer> getValues(int seed) {
    List<Integer> values = new ArrayList<>();
    int interations = 0;
    int current = seed;
    values.add(seed);
    while(interations < MAX_ITERATIONS) {
      System.out.println(current);
      current = getNext(current);
      values.add(current);
      if (current == 1) {
        values.add(1);
        System.out.println(1);
        break;
      } interations++;
    } return values;
  }
}
