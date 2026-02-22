
public class Exercise1 {

    public static void main(String[] args) {

        String str = "Java Exercises";

        // Print original string
        System.out.println("Original String = " + str);

        // Get the character at positions 0 and 10
        int index1 = str.charAt(0);   // ASCII value of character at position 0
        int index2 = str.charAt(10);  // ASCII value of character at position 10

        // Print characters
        System.out.println("The character at position 0 is " + (char) index1);
        System.out.println("The character at position 10 is " + (char) index2);
    }
}