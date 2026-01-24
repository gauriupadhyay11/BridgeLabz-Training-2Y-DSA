import java.util.*;

public class RemoveDuplicatesStringBuilder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();

        HashSet<Character> set = new HashSet<>();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (!set.contains(ch)) {
                set.add(ch);
                sb.append(ch);
            }
        }

        System.out.println(sb.toString());
    }
}
