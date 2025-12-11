import java.util.ArrayList;

public class ArrayLists {
    public static void main(String[] args) {
        // ArrayList with Object type Integer
        ArrayList<Integer> list = new ArrayList<>();

        // it doesn't work with primitives
        // ArrayList<int> list2 = new ArrayList<>(); // Uncomment to see error

        // Add values with add method and without worrying about size
        list.add(1);
        list.add(2);
        list.add(3);

        // works with enhanced for-loops
        for (int n : list) {
            System.out.println(n);
        }
    }
}
