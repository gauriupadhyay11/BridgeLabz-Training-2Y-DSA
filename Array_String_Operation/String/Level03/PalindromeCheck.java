import java.util.*;

public class PalindromeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();

        boolean logic1 = palindromeCompare(text);
        boolean logic2 = palindromeRecursive(text, 0, text.length() - 1);
        boolean logic3 = palindromeArray(text);

        System.out.println("Logic 1: " + logic1);
        System.out.println("Logic 2: " + logic2);
        System.out.println("Logic 3: " + logic3);
    }

    public static boolean palindromeCompare(String s) {
        int start = 0;
        int end = s.length() - 1;

        while (start < end) {
            if (s.charAt(start) != s.charAt(end)) return false;
            start++;
            end--;
        }
        return true;
    }

    public static boolean palindromeRecursive(String s, int start, int end) {
        if (start >= end) return true;
        if (s.charAt(start) != s.charAt(end)) return false;
        return palindromeRecursive(s, start + 1, end - 1);
    }

    public static char[] reverseString(String s) {
        int len = s.length();
        char[] rev = new char[len];
        for (int i = 0; i < len; i++) {
            rev[i] = s.charAt(len - 1 - i);
        }
        return rev;
    }

    public static boolean palindromeArray(String s) {
        char[] original = s.toCharArray();
        char[] reversed = reverseString(s);

        if (original.length != reversed.length) return false;

        for (int i = 0; i < original.length; i++) {
            if (original[i] != reversed[i]) return false;
        }
        return true;
    }
}
