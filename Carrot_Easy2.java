
import java.util.*;

public class Carrot_Easy2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int ct = sc.nextInt();

        for (int t = 0; t < ct; t++) {
            int n = sc.nextInt();
            int m = sc.nextInt();

            int[] cnt = new int[m + 1];
            int[] psum = new int[m + 1];

            for (int i = 0; i < n; i++) {
                int curr = sc.nextInt();
                cnt[curr]++;
            }

            for (int i = 1; i <= m; i++) {
                psum[i] = psum[i - 1] + cnt[i];
            }

            long[] ans = new long[m + 1];

            for (int cut = 1; cut <= Math.min(m, 18); cut++) {
                long maxc = 0;

                for (int x = 1; x <= m; x++) {
                    long currc = 0;

                    for (int mul = 1; mul * x <= m; mul++) {
                        int lt = mul * x;
                        int rt = lt + x - 1;

                        currc += Math.min((long) mul, (1L << cut) - 1)
                                * (psum[Math.min(rt, m)] - psum[lt - 1]);
                    }

                    if ((1L << cut) * x <= m) {
                        currc += cnt[(int) ((1L << cut) * x)];
                    }

                    maxc = Math.max(maxc, currc);
                }

                ans[cut] = maxc;
            }

            for (int cut = 1; cut <= m; cut++) {
                System.out.print(ans[Math.min(cut, 18)]);

                if (cut == m) {
                    System.out.println();
                } else {
                    System.out.print(" ");
                }
            }
        }
    }
}
