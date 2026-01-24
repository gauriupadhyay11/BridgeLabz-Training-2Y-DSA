import java.util.*;

public class StringCompare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s1 = sc.next();
        String s2 = sc.next();

        boolean manual = compareStrings(s1, s2);
        boolean builtin = s1.equals(s2);

        System.out.println("Manual comparison: " + manual);
        System.out.println("Built-in equals(): " + builtin);

        if (manual == builtin) {
            System.out.println("Both results match");
        } else {
            System.out.println("Results do not match");
        }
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
