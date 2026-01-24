import java.util.*;

public class FirstNonRepeating {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();

        char result = firstNonRepeating(text);

        System.out.println(result);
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

    public static char firstNonRepeating(String s) {
        int[] freq = new int[256];

        int len = findLength(s);

        for (int i = 0; i < len; i++) {
            char ch = s.charAt(i);
            freq[ch]++;
        }

        for (int i = 0; i < len; i++) {
            char ch = s.charAt(i);
            if (freq[ch] == 1) return ch;
        }

        return '\0';
    }
}
