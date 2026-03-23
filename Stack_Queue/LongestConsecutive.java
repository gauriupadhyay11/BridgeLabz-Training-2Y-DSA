import java.util.*;

class LongestConsecutiveSequence {

    static int longestSequence(int[] nums) {

        Set<Integer> set = new HashSet<>();

        for (int x : nums) {
            set.add(x);
        }

        int maxLen = 0;

        for (int x : set) {

            if (!set.contains(x - 1)) {

                int current = x;
                int len = 1;

                while (set.contains(current + 1)) {
                    current++;
                    len++;
                }

                maxLen = Math.max(maxLen, len);
            }
        }

        return maxLen;
    }
}

public class LongestConsecutive{

    public static void main(String[] args) {

        int arr[] = {100, 4, 200, 1, 3, 2};

        int ans =
                LongestConsecutiveSequence.longestSequence(arr);

        System.out.println(ans);
    }
}