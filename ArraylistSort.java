import java.util.ArrayList;
import java.util.Collections;

public class ArraylistSort {
     public static void main(String args[]) {
          ArrayList<Integer> list = new ArrayList<>();
          list.add(2); // o(1)
          list.add(5);
          list.add(9);
          list.add(3);
          list.add(6);
          System.out.println(list);
          Collections.sort(list); // ascending
          System.out.println(list);

          // descending
          Collections.sort(list, Collections.reverseOrder());
          // comparator - fnx logic
          System.out.println(list);
     }
}
