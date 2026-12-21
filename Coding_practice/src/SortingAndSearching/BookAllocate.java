
import java.util.*;

class BookAllocate {

    public static void main(String[] args) {

        int[] arr = {2, 1, 3, 4};
        int n = 4;
        int m = 2;

        System.out.println("Book Allocation: " +
                allocateBook(arr, n, m));
    }
    //Time Complexity of this code is ---- > O(logN * n)
    public static boolean isValid(int[] arr, int n, int m,
                                  int maxAllowedPages) { //TC - O(n)

        int students = 1;
        long pages = 0;

        for (int i = 0; i < n; i++) {

            if (pages + arr[i] <= maxAllowedPages) {
                pages += arr[i];
            } else {
                students++;
                pages = arr[i];
            }
        }

        return students <= m;
    }

    public static int allocateBook(int[] arr, int n, int m) { // TC - O(logN)

        if (m > n) {
            return -1;
        }

        int max = 0;
        int sum = 0;

        for (int i = 0; i < n; i++) {
            max = Math.max(max, arr[i]);
            sum += arr[i];
        }

        int st = max;
        int end = sum;
        int ans = -1;

        while (st <= end) {

            int mid = st + (end - st) / 2;

            if (isValid(arr, n, m, mid)) {
                ans = mid;
                end = mid - 1;
            } else {
                st = mid + 1;
            }
        }

        return ans;
    }
}
