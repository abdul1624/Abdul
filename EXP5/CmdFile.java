import java.io.FileWriter;
import java.io.IOException;
public class CmdFile {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java CmdFile <text>");
            return;
        }
        String data = args[0];
        try (FileWriter output = new FileWriter("output.txt")) {
            output.write(data);
           System.out.println("written to output.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
