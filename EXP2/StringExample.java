

public class StringExample {

    public static void main(String args[]) {

        // creating string by Java string literal
        String s1 = "java";

        // creating character array
        char ch[] = {'s','t','r','i','n','g','s'};

        // converting char array to string
        String s2 = new String(ch);

        // creating Java string by new keyword
        String s3 = new String("example");

        System.out.println("s1 = " + s1);
        System.out.println("s2 = " + s2);
        System.out.println("s3 = " + s3);
    }
}