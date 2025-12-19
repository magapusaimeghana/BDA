import java.util.*;

public class SetExample {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<Integer>();
        set.add(40);
        set.add(70);
        set.add(60);
        set.add(60); 
        System.out.println("Set after adding elements: " + set);
        set.remove(10);
        System.out.println("After removing 10: " + set);
                System.out.println("Contains 20? " + set.contains(20));
        System.out.println("Size of set: " + set.size());
        System.out.print("Set elements: ");
        for (int x : set) {
            System.out.print(x + " ");
        }
        set.clear();
        System.out.println("\nAfter clear: " + set);

    }
}
