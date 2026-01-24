import java.util.*;

public class UniqueCharFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();

        String[][] result = frequencyUsingUnique(text);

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

    public static char[] uniqueCharacters(String s) {
        int len = findLength(s);

        char[] temp = new char[len];
        int uIndex = 0;

        for (int i = 0; i < len; i++) {
            char current = s.charAt(i);
            boolean exists = false;

            for (int j = 0; j < uIndex; j++) {
                if (temp[j] == current) {
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                temp[uIndex] = current;
                uIndex++;
            }
        }

        char[] unique = new char[uIndex];
        for (int i = 0; i < uIndex; i++) {
            unique[i] = temp[i];
        }

        return unique;
    }

    public static String[][] frequencyUsingUnique(String s) {
        int len = findLength(s);

        int[] freq = new int[256];

        for (int i = 0; i < len; i++) {
            char ch = s.charAt(i);
            freq[ch]++;
        }

        char[] unique = uniqueCharacters(s);

        String[][] table = new String[unique.length][2];

        for (int i = 0; i < unique.length; i++) {
            char ch = unique[i];
            table[i][0] = String.valueOf(ch);
            table[i][1] = String.valueOf(freq[ch]);
        }

        return table;
    }
}
