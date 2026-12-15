import java.util.*;

public class CWriteAndErase {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int count = 0;
        int n = scan.nextInt();
        scan.nextLine();
        HashMap<Integer,Boolean> map = new HashMap<>();
        for(int i=0;i<n;i++){
            int val = scan.nextInt();
            scan.nextLine();
            if(map.containsKey(val)){
                map.put(val,!map.get(val));
            }else{
                map.put(val,true);
            }
        }
        for(int k :  map.keySet()){
            if(map.get(k)) count++;
        }
        System.out.println(count);
    }
}
