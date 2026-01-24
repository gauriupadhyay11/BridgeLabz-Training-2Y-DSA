import java.io.*;

public class FileReaderLineByLine {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("input.txt");
            BufferedReader br = new BufferedReader(fr);

            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();
            fr.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
