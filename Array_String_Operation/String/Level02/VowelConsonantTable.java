import java.util.*;

public class VowelConsonantTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();

        String[][] result = analyzeCharacters(text);

        displayTable(result);
    }

    public static String checkCharType(char ch) {
        if (ch >= 'A' && ch <= 'Z') {
            ch = (char)(ch + 32);
        }

        if (ch >= 'a' && ch <= 'z') {
            if (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
                return "Vowel";
            } else {
                return "Consonant";
            }
        }

        return "Not a Letter";
    }

    public static String[][] analyzeCharacters(String s) {
        int len = 0;

        while (true) {
            try {
                s.charAt(len);
                len++;
            } catch (Exception e) {
                break;
            }
        }

        String[][] table = new String[len][2];

        for (int i = 0; i < len; i++) {
            char ch = s.charAt(i);
            table[i][0] = String.valueOf(ch);
            table[i][1] = checkCharType(ch);
        }

        return table;
    }

    public static void displayTable(String[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i][0] + "    " + arr[i][1]);
        }
    }
}
