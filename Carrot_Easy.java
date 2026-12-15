
import java.util.*;

public class Carrot_Easy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int q = sc.nextInt();

        for (int t = 0; t < q; t++) {
            int n = sc.nextInt();
            int m = sc.nextInt();

            int[] arr = new int[n];
            int[] cnt = new int[m + 1];

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
                cnt[arr[i]]++;
            }

            int[] psum = new int[m + 1];

            for (int i = 1; i <= m; i++) {
                psum[i] = psum[i - 1] + cnt[i];
            }

            int ans = 0;

            for (int i = 1; i <= m; i++) {
                int carrotsum = psum[m] - psum[i] + cnt[i];

                if (2 * i <= m) {
                    carrotsum += cnt[2 * i];
                }

                ans = Math.max(ans, carrotsum);
            }

            System.out.println(ans);
        }
    }
}
