
import java.util.*;

public class EOneTimeCuppon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int tc = sc.nextInt();

        for (int t = 0; t < tc; t++) {
            int n = sc.nextInt();

            int[] a = new int[n];
            int[] b = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            for (int i = 0; i < n; i++) {
                b[i] = sc.nextInt();
            }

            int[] diff = new int[n];

            for (int i = 0; i < n; i++) {
                diff[i] = Math.abs(a[i] - b[i]);
            }
        }

        sc.close();
    }
}
