import java.util.*;

public class SplitTextCompare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();

        String[] manual = splitWords(text);
        String[] builtin = text.split(" ");

        boolean same = compareArrays(manual, builtin);

        System.out.println("Manual words:");
        for (String w : manual) {
            System.out.println(w);
        }

        System.out.println("Built-in words:");
        for (String w : builtin) {
            System.out.println(w);
        }

        System.out.println("Both match: " + same);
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

    public static String[] splitWords(String s) {
        int len = findLength(s);

        int spaceCount = 0;
        for (int i = 0; i < len; i++) {
            if (s.charAt(i) == ' ') {
                spaceCount++;
            }
        }

        int[] spaceIndexes = new int[spaceCount];
        int idx = 0;

        for (int i = 0; i < len; i++) {
            if (s.charAt(i) == ' ') {
                spaceIndexes[idx] = i;
                idx++;
            }
        }

        String[] words = new String[spaceCount + 1];

        int start = 0;
        for (int i = 0; i < spaceCount; i++) {
            int end = spaceIndexes[i];
            String word = "";
            for (int j = start; j < end; j++) {
                word += s.charAt(j);
            }
            words[i] = word;
            start = end + 1;
        }

        String last = "";
        for (int i = start; i < len; i++) {
            last += s.charAt(i);
        }
        words[spaceCount] = last;

        return words;
    }

    public static boolean compareArrays(String[] a, String[] b) {
        if (a.length != b.length) return false;
        for (int i = 0; i < a.length; i++) {
            if (!a[i].equals(b[i])) return false;
        }
        return true;
    }
}
