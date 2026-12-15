import java.util.Scanner;

public class DOutWeight {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];
        for(int i=0;i<n;i++) a[i] = scan.nextInt();
        scan.nextLine();
        for(int i=0;i<n;i++) b[i] = scan.nextInt();
        long aMore = 0;
        long bMore = 0;
        for(int i=0;i<n;i++){
            if(a[i] > b[i]){
                aMore += (a[i]-b[i]);
            }else{
                bMore += (b[i]-a[i]);
            }
        }
        if(aMore == 0 || bMore == 0){
            System.out.println("No");
            return;
        }
        if(aMore > bMore) {
            System.out.println("Yes");
            for(int i=0;i<n;i++) System.out.print(a[i] + " ");
        }else{
            System.out.println("Yes");
            for(int i=0;i<n;i++) System.out.print(a[i] + " ");
        }
    }
}
