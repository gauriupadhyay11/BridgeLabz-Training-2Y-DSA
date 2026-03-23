import java.util.*;

class PairWithGivenSumChecker {

    static boolean hasPair(int arr[], int target) {

        Set<Integer> set = new HashSet<>();

        for (int x : arr) {

            if (set.contains(target - x)) {
                return true;
            }

            set.add(x);
        }

        return false;
    }
}

public class PairWithGivenSum {

    public static void main(String[] args) {

        int arr[] = {2, 7, 11, 15};
        int target = 9;

        boolean ans =
                PairWithGivenSumChecker.hasPair(arr, target);

        System.out.println(ans);
    }
}