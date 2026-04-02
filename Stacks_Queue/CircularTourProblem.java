import java.util.*;

class PetrolPump {
    int petrol;
    int distance;

    PetrolPump(int p, int d) {
        petrol = p;
        distance = d;
    }
}

class CircularTourSolver {

    static int findStart(PetrolPump arr[], int n) {

        Queue<Integer> q = new LinkedList<>();

        int start = 0;
        int currPetrol = 0;

        for (int i = 0; i < n; i++) {

            currPetrol += arr[i].petrol - arr[i].distance;
            q.add(i);

            while (currPetrol < 0 && !q.isEmpty()) {
                int idx = q.poll();
                currPetrol -= arr[idx].petrol - arr[idx].distance;
                start = idx + 1;
            }
        }

        if (q.size() == n) {
            return start;
        }

        return -1;
    }
}

public class CircularTourProblem {

    public static void main(String[] args) {

        PetrolPump arr[] = {
                new PetrolPump(6, 4),
                new PetrolPump(3, 6),
                new PetrolPump(7, 3)
        };

        int start = CircularTourSolver.findStart(arr, arr.length);

        System.out.println(start);
    }
}