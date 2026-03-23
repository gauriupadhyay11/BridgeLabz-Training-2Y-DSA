import java.util.*;

class StockSpanCalculator {

    static int[] calculateSpan(int price[]) {

        int n = price.length;
        int span[] = new int[n];

        Stack<Integer> st = new Stack<>();

        st.push(0);
        span[0] = 1;

        for (int i = 1; i < n; i++) {

            while (!st.isEmpty() && price[st.peek()] <= price[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                span[i] = i + 1;
            } else {
                span[i] = i - st.peek();
            }

            st.push(i);
        }

        return span;
    }
}

public class StockSpanProblem{

    public static void main(String[] args) {

        int price[] = {100, 80, 60, 70, 60, 75, 85};

        int span[] = StockSpanCalculator.calculateSpan(price);

        for (int x : span) {
            System.out.print(x + " ");
        }
    }
}