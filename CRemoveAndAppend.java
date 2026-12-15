import java.util.*;

public class CRemoveAndAppend {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int m = scan.nextInt();
        int[] arr = new int[n+1];
        for(int i=1;i<=n;i++){
            int val = scan.nextInt();
            arr[val] = i; 
        }
        int next = n+1;
        for(int i=0;i<m;i++){
            int val = scan.nextInt();
            arr[val] = next++;
        }
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=1;i<=n;i++){
            map.put(arr[i],i);
        }
        Arrays.sort(arr);
        for(int i=1;i<=n;i++){
            System.out.print(map.get(arr[i]) + " ");
        }
    }
}
