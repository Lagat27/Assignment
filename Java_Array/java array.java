import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Integer> arr = new ArrayList<>();

        // Creation + Insertions
        arr.add(10);
        arr.add(20);
        arr.add(30);
        arr.add(40);
        arr.add(1, 15);  

        // Deletion
        arr.remove(Integer.valueOf(20));
        arr.remove(2);                    

        // Traversal
        for (int n : arr)
            System.out.println(n);
    }
}
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Integer> arr = new ArrayList<>();

        // Creation + Insertions
        arr.add(10);
        arr.add(20);
        arr.add(30);
        arr.add(40);
        arr.add(1, 15);  

        // Deletion
        arr.remove(Integer.valueOf(20));  
        arr.remove(2);                    

        // Traversal
        for (int n : arr)
            System.out.println(n);
    }
}
