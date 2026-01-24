import java.util.*;

public class SearchSentence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine();

        String[] sentences = new String[n];
        for (int i = 0; i < n; i++) {
            sentences[i] = sc.nextLine();
        }

        String word = sc.nextLine();

        String result = findSentence(sentences, word);

        System.out.println(result);
    }

    public static String findSentence(String[] arr, String word) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].contains(word)) {
                return arr[i];
            }
        }
        return "Not Found";
    }
}
