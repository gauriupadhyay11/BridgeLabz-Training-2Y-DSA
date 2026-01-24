import java.io.*;

public class InputToFile {
    public static void main(String[] args) {
        try {
            InputStreamReader isr = new InputStreamReader(System.in);
            BufferedReader br = new BufferedReader(isr);

            FileWriter fw = new FileWriter("output.txt");

            String text;

            while (true) {
                text = br.readLine();
                if (text.equals("exit")) break;
                fw.write(text + "\n");
            }

            fw.close();
            br.close();
            isr.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
