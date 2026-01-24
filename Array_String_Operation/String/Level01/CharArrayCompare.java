import java.util.*;

public class CharArrayCompare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.next();

        char[] manual = getChars(text);
        char[] builtin = text.toCharArray();

        boolean same = compareArrays(manual, builtin);

        System.out.println("Manual characters:");
        for (char c : manual) {
            System.out.print(c + " ");
        }

        System.out.println("\nBuilt-in characters:");
        for (char c : builtin) {
            System.out.print(c + " ");
        }

        System.out.println("\nArrays match: " + same);
    }

    public static char[] getChars(String s) {
        char[] arr = new char[s.length()];
        for (int i = 0; i < s.length(); i++) {
            arr[i] = s.charAt(i);
        }
        return arr;
    }

    public static boolean compareArrays(char[] a, char[] b) {
        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }
        return true;
    }
}
