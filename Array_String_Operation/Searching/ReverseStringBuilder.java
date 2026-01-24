import java.util.*;

public class ReverseStringBuilder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();

        StringBuilder sb = new StringBuilder();
        sb.append(text);

        String reversed = sb.reverse().toString();

        System.out.println(reversed);
    }
}
