import java.util.*;

class StackSorter {

    static void sortStack(Stack<Integer> st) {
        if (!st.isEmpty()) {
            int x = st.pop();
            sortStack(st);
            insertSorted(st, x);
        }
    }

    static void insertSorted(Stack<Integer> st, int x) {
        if (st.isEmpty() || st.peek() <= x) {
            st.push(x);
            return;
        }

        int temp = st.pop();
        insertSorted(st, x);
        st.push(temp);
    }
}

public class SortStackUsingRecursion {
    public static void main(String[] args) {

        Stack<Integer> st = new Stack<>();

        st.push(30);
        st.push(10);
        st.push(50);
        st.push(20);
        st.push(40);

        StackSorter.sortStack(st);

        while (!st.isEmpty()) {
            System.out.print(st.pop() + " ");
        }
    }
}