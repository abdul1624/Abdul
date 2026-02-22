import cse.stuinfo;
import java.io.IOException;

public class MainNew {

    public static void main(String[] args) {

        try {
            stuinfo student = new stuinfo();  // create object
            student.getData();                // call method
        }
        catch(IOException e) {
            System.out.println("An error occurred while reading input");
            e.printStackTrace();
        }
    }
}
