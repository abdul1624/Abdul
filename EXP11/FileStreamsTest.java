import java.io.*;

class FileStreamsTest {

    public static void main(String[] args) {

        try {

            File inputFile = new File("C:\\java programs\\EXP11\\sample.txt");
            File outputFile = new File("outwrite.txt");

            FileInputStream fis = new FileInputStream(inputFile);
            FileOutputStream fos = new FileOutputStream(outputFile);

            int c;

            // Read from sample.txt and write into outwrite.txt
            while ((c = fis.read()) != -1) {
                fos.write(c);
            }

            fis.close();
            fos.close();

            System.out.println("File copied successfully.");

        } catch (FileNotFoundException e) {
            System.err.println("FileStreams Test: " + e);
        } catch (IOException e) {
            System.err.println("FileStreams Test: " + e);
        }
    }
}