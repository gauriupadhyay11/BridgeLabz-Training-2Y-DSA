import java.util.*;

public class NestedLoopFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();

        String[] result = frequencyNested(text);

        for (int i = 0; i < result.length; i++) {
            if (result[i] != null) {
                System.out.println(result[i]);
            }
        }
    }

    public static String[] frequencyNested(String s) {
        char[] ch = s.toCharArray();
        int[] freq = new int[ch.length];

        for (int i = 0; i < ch.length; i++) {
            if (ch[i] == '0') continue;

            freq[i] = 1;
            for (int j = i + 1; j < ch.length; j++) {
                if (ch[i] == ch[j]) {
                    freq[i]++;
                    ch[j] = '0';
                }
            }
        }

        String[] result = new String[ch.length];

        for (int i = 0; i < ch.length; i++) {
            if (ch[i] != '0') {
                result[i] = ch[i] + " = " + freq[i];
            }
        }

        return result;
    }
}
