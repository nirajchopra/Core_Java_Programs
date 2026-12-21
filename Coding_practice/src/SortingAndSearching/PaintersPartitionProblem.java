
import java.util.*;

class PaintersPartitionProblem {

    public static void main(String[] args) {

        int[] arr = {40, 30, 10, 20};
        int n = 4;
        int m = 2;

        System.out.println("Painter's Partition Problem: " +
                timeToPaint(arr, n, m));
    }

    public static boolean isPossible(int[] arr, int n, int m,
                                  int maxAllowedTime) { // O(n)

        int painters = 1;
        long time = 0;

        for (int i = 0; i < n; i++) {

            if (time + arr[i] <= maxAllowedTime) {
                time += arr[i];
            } else {
                painters++;
                time = arr[i];
            }
        }

        return painters <= m;
    }

    public static int timeToPaint(int[] arr, int n, int m) { // TC --- > O(log(sum) * n)

        if (m > n) {
            return -1;
        }

        int max = 0;
        int sum = 0;

        for (int i = 0; i < n; i++) { // O(n)
            max = Math.max(max, arr[i]);
            sum += arr[i];
        }

        int st = max;
        int end = sum;
        int ans = -1;

        while (st <= end) { //O(log(sum))

            int mid = st + (end - st) / 2;

            if (isPossible(arr, n, m, mid)) {
                ans = mid;
                end = mid - 1;
            } else {
                st = mid + 1;
            }
        }

        return ans;
    }
}
