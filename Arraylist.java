import java.util.ArrayList;

public class Arraylist {
    public static void main(String args[]) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1); // o(1)
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(1, 9); // o(n)
        System.out.println(list);

        // get opration o(1)
        int element = list.get(2);
        System.out.println(list);

        // Delete
        list.remove(2);
        System.out.println(list);

        // set
        list.set(2, 10);
        System.out.println(list);

        // contains
        System.out.println(list.contains(1));
        System.out.println(list.contains(11));

        // Size of Array list
        System.out.println(list.size());

        // print the arraylist
        System.out.println("print the arraylist");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
        System.out.println();

        // set
        list.set(2, 10);
        System.out.println(list);

        // Reverse print
        System.out.println("Revrese");
        for (int i = list.size() - 1; i >= 0; i--) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();

        // find maximum
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < list.size(); i++) {
            if (max < list.get(i)) {
                max = list.get(i);
            }
        }
        System.out.println("max element =" + max);

        // 2 second method

        for (int i = 0; i < list.size(); i++) {
            // if(max < list.get(i)){
            // max = list.get(i);
            // }
            max = Math.max(max, list.get(i));
        }
        System.out.println("max element =" + max);

    }
}
