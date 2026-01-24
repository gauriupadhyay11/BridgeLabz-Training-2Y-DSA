import java.util.*;

public class CharacterFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();

        String[][] result = frequencyTable(text);

        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i][0] + " = " + result[i][1]);
        }
    }

    public static int findLength(String s) {
        int count = 0;
        while (true) {
            try {
                s.charAt(count);
                count++;
            } catch (Exception e) {
                break;
            }
        }
        return count;
    }

    public static String[][] frequencyTable(String s) {
        int[] freq = new int[256];
        int len = findLength(s);

        for (int i = 0; i < len; i++) {
            char ch = s.charAt(i);
            freq[ch]++;
        }

        char[] seen = new char[len];
        int index = 0;

        for (int i = 0; i < len; i++) {
            char ch = s.charAt(i);
            boolean exists = false;

            for (int j = 0; j < index; j++) {
                if (seen[j] == ch) {
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                seen[index] = ch;
                index++;
            }
        }

        String[][] result = new String[index][2];

        for (int i = 0; i < index; i++) {
            char ch = seen[i];
            result[i][0] = String.valueOf(ch);
            result[i][1] = String.valueOf(freq[ch]);
        }

        return result;
    }
}
