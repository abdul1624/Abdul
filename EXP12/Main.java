import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {

        int i;

        // Creating 2D ArrayList
        ArrayList<ArrayList<Integer>> array_list = new ArrayList<ArrayList<Integer>>();

        // Row 0
        array_list.add(new ArrayList<Integer>());
        array_list.get(0).add(101); // student id
        array_list.get(0).add(75);  // avg percentage

        // Row 1
        array_list.add(new ArrayList<Integer>());
        array_list.get(1).add(102);
        array_list.get(1).add(96);

        // Row 2
        array_list.add(new ArrayList<Integer>());
        array_list.get(2).add(103);
        array_list.get(2).add(95);

        // Row 3
        array_list.add(new ArrayList<Integer>());
        array_list.get(3).add(104);
        array_list.get(3).add(45);

        // Row 4
        array_list.add(new ArrayList<Integer>());
        array_list.get(4).add(105);
        array_list.get(4).add(96);

        // Reading student id
        BufferedReader obj = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter student id to search:");
        int sid = Integer.parseInt(obj.readLine());

        System.out.println("2D ArrayList:");
        System.out.println(array_list);

        for (i = 0; i < array_list.size(); i++) {
            if (array_list.get(i).contains(sid)) {
                System.out.println("The details are as follows:");
                System.out.println(array_list.get(i));
                break;
            }
        }

        if (i == array_list.size()) {
            System.out.println("No such id exists");
        }
    }
}