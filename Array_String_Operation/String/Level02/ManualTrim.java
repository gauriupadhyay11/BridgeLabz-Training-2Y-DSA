import java.util.*;

public class ManualTrim {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();

        int[] range = trimRange(text);
        String manual = manualSubstring(text, range[0], range[1]);
        String builtin = text.trim();

        boolean same = compareStrings(manual, builtin);

        System.out.println("Manual Trim: " + manual);
        System.out.println("Built-in Trim: " + builtin);
        System.out.println("Both match: " + same);
    }

    public static int[] trimRange(String s) {
        int start = 0;
        int end = findLength(s) - 1;

        while (start <= end) {
            try {
                if (s.charAt(start) == ' ') start++;
                else break;
            } catch (Exception e) { break; }
        }

        while (end >= start) {
            try {
                if (s.charAt(end) == ' ') end--;
                else break;
            } catch (Exception e) { break; }
        }

        return new int[]{start, end + 1};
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

    public static String manualSubstring(String s, int start, int end) {
        String result = "";
        for (int i = start; i < end; i++) {
            result += s.charAt(i);
        }
        return result;
    }

    public static boolean compareStrings(String a, String b) {
        int lenA = findLength(a);
        int lenB = findLength(b);

        if (lenA != lenB) return false;

        for (int i = 0; i < lenA; i++) {
            if (a.charAt(i) != b.charAt(i)) return false;
        }

        return true;
    }
}
