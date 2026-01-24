import java.util.*;

public class UniqueCharacters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();

        char[] unique = findUnique(text);

        for (int i = 0; i < unique.length; i++) {
            System.out.println(unique[i]);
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

    public static char[] findUnique(String s) {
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
}
