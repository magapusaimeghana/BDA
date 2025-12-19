import java.util.*;
class LinkedListExample {
    public static void main(String[] args) {
        LinkedList<Integer> ll = new LinkedList<Integer>();
        ll.add(30);
        ll.add(40);
        ll.addFirst(10);
        ll.addLast(60);   
        System.out.println("Linked List elements"+ll);
        System.out.println("The removed elements are: "+ll.remove() + " " + ll.removeLast());
        System.out.println("After Removal: "+ll);
        System.out.println("Element at 0 index: "+ll.get(0));
        ll.set(1, 100);
        System.out.println("The updated list: "+ll);
        System.out.println("Size of list: " + ll.size());
        System.out.println("Is list empty? " + ll.isEmpty());
        System.out.println("Contains 20? " + ll.contains(20));
        ll.clear();
        System.out.println("List after clear: " + ll); 
    }
}
