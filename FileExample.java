import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileExample {

    public static void main(String[] args) {
        String fileName = "myfile.txt";

        // Step 1: Write text into the file
        try (FileWriter fw = new FileWriter(fileName)) {
            fw.write("Hello Java File Handling!");
            System.out.println("Step 1: Text written to " + fileName);
        } catch (IOException e) {
            System.out.println("Error while writing the file: " + e.getMessage());
            return; // stop here, there is nothing to read
        }

        // Step 2: Read the text back from the same file
        try (FileReader fr = new FileReader(fileName)) {
            System.out.println("Step 2: Reading from " + fileName);
            int c;
            while ((c = fr.read()) != -1) {
                System.out.print((char) c);
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("Error while reading the file: " + e.getMessage());
        }
    }
}