import java.util.Arrays;
import java.util.Scanner;

public class CSnukeFestival {
    
    // Helper method to take input and sort the array
    public static void getInput(Scanner sc, int[] arr, int n) {
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr); // Sort once after reading all elements
    }

    // Custom implementation of C++ std::upper_bound
    // Returns the first index where arr[index] > target
    public static int upperBound(int[] arr, int target) {
        int low = 0, high = arr.length;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] <= target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        
        int n = sc.nextInt();
        int[] up = new int[n];
        int[] mid = new int[n];
        int[] low = new int[n];

        getInput(sc, up, n);
        getInput(sc, mid, n);
        getInput(sc, low, n);

        long[] pm = new long[n];

        // Count elements in 'low' strictly greater than mid[i]
        for (int i = 0; i < n; i++) {
            int idx = upperBound(low, mid[i]);
            if (idx < n) {
                pm[i] = n - idx;
            }
        }

        // Build prefix sum array (Fixed loop start and += operator)
        for (int i = 1; i < n; i++) {
            pm[i] += pm[i - 1];
        }

        long ans = 0;

        // Count valid triplets (up[i] < mid[j] < low[k])
        for (int i = 0; i < n; i++) {
            int midx = upperBound(mid, up[i]);
            if (midx < n) {
                ans += pm[n - 1] - (midx == 0 ? 0 : pm[midx - 1]);
            }
        }

        System.out.println(ans);
        sc.close();
    }
}
