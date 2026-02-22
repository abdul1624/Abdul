 import java.util.*;

public class LinkedList3 {

    public static void main(String[] args) {

        LinkedList<String> samplelist = new LinkedList<String>();

        samplelist.add("Ravi");
        samplelist.add("Vijay");
        samplelist.add("Ajay");
        samplelist.add("Anuj");
        samplelist.add("Gaurav");
        samplelist.add("Harsh");
        samplelist.add("Virat");
        samplelist.add("Gaurav");
        samplelist.add("Harsh");
        samplelist.add("Amit");

        System.out.println("Initial list of elements: " + samplelist);

        // Removing specific element
        samplelist.remove("Vijay");
        System.out.println("After invoking remove(object) method: " + samplelist);

        // Removing element based on index
        samplelist.remove(2);
        System.out.println("After invoking remove(index) method: " + samplelist);

        LinkedList<String> samplelist2 = new LinkedList<String>();

        samplelist2.add("Ravi");
        samplelist2.add("Hanumat");

        // Adding new elements from one list to another
        samplelist.addAll(samplelist2);
        System.out.println("Updated list: " + samplelist);

        // Removing all elements of second list
        samplelist.removeAll(samplelist2);
        System.out.println("After invoking removeAll() method: " + samplelist);

        // Removing first element
        samplelist.removeFirst();
        System.out.println("After invoking removeFirst() method: " + samplelist);

        // Removing last element
        samplelist.removeLast();
        System.out.println("After invoking removeLast() method: " + samplelist);

        // Removing first occurrence
        samplelist.removeFirstOccurrence("Gaurav");
        System.out.println("After invoking removeFirstOccurrence() method: " + samplelist);

        // Removing last occurrence
        samplelist.removeLastOccurrence("Harsh");
        System.out.println("After invoking removeLastOccurrence() method: " + samplelist);

        // Clearing list
        samplelist.clear();
        System.out.println("After invoking clear() method: " + samplelist);
    }
}