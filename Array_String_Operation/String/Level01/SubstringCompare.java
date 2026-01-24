import java.util.*;

public class SubstringCompare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.next();
        int start = sc.nextInt();
        int end = sc.nextInt();

        String manualSubstring = createSubstring(text, start, end);
        String builtinSubstring = text.substring(start, end);

        boolean same = compareStrings(manualSubstring, builtinSubstring);

        System.out.println("Manual substring: " + manualSubstring);
        System.out.println("Built-in substring: " + builtinSubstring);
        System.out.println("Both substrings match: " + same);
    }

    public static String createSubstring(String s, int start, int end) {
        String result = "";
        for (int i = start; i < end; i++) {
            result += s.charAt(i);
        }
        return result;
    }

    public static boolean compareStrings(String a, String b) {
        if (a.length() != b.length()) {
            return false;
        }
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) {
                return false;
            }
        }
        return true;
    }
}
