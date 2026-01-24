import java.util.*;

public class ShortestLongestWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();

        String[] words = splitWords(text);
        String[][] table = wordLengthTable(words);
        int[] result = findShortestLongest(table);

        String shortest = table[result[0]][0];
        String longest = table[result[1]][0];

        System.out.println("Shortest word: " + shortest);
        System.out.println("Longest word: " + longest);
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
            if (s.charAt(i) == ' ') spaceCount++;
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
            String w = "";
            for (int j = start; j < end; j++) w += s.charAt(j);
            words[i] = w;
            start = end + 1;
        }

        String last = "";
        for (int i = start; i < len; i++) last += s.charAt(i);
        words[spaceCount] = last;

        return words;
    }

    public static String[][] wordLengthTable(String[] words) {
        String[][] table = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            table[i][0] = words[i];
            table[i][1] = String.valueOf(findLength(words[i]));
        }
        return table;
    }

    public static int[] findShortestLongest(String[][] table) {
        int shortestIndex = 0;
        int longestIndex = 0;

        for (int i = 1; i < table.length; i++) {
            int currLen = Integer.valueOf(table[i][1]);
            int shortestLen = Integer.valueOf(table[shortestIndex][1]);
            int longestLen = Integer.valueOf(table[longestIndex][1]);

            if (currLen < shortestLen) shortestIndex = i;
            if (currLen > longestLen) longestIndex = i;
        }

        return new int[]{shortestIndex, longestIndex};
    }
}
