import java.util.*;

class SlidingWindowMaximum {

    static int[] maxSlidingWindow(int arr[], int k) {

        int n = arr.length;
        int res[] = new int[n - k + 1];

        Deque<Integer> dq = new ArrayDeque<>();

        int j = 0;

        for (int i = 0; i < n; i++) {

            while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }

            while (!dq.isEmpty() && arr[dq.peekLast()] <= arr[i]) {
                dq.pollLast();
            }

            dq.offerLast(i);

            if (i >= k - 1) {
                res[j++] = arr[dq.peekFirst()];
            }
        }

        return res;
    }
}

public class SlidingWindowMaximum {

    public static void main(String[] args) {

        int arr[] = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;

        int res[] = SlidingWindowMaximum.maxSlidingWindow(arr, k);

        for (int x : res) {
            System.out.print(x + " ");
        }
    }
}