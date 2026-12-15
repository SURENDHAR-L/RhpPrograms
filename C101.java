import java.util.Scanner;

public class C101 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int testCases = scan.nextInt();
        for(int j=0;j<testCases;j++){
            int n = scan.nextInt();
            int[] arr = new int[n];
            for(int i=0;i<n;i++){
                arr[i] = scan.nextInt();
            }
            int l = 0;
            int r = n-1;
            while(l < n && arr[l] == 0) l++;
            while(r >= 0 && arr[r] == 0) r--;
            if(l<n) arr[l] = 1;
            if(l < r){
                l += 1;
                while(l < r){
                    if(arr[l] == -1){
                         arr[l] = 0;
                    }
                    l++;
                }
            }
            if(r >= 0) arr[r] = 1;
                for(int i=0;i<n;i++) System.out.print(arr[i] + " ");
                System.out.println();
        }
    }
}
