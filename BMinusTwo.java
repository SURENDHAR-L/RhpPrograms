import java.util.*;

public class BMinusTwo {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int testCases = scan.nextInt();
        for(int j=0;j<testCases;j++){
            int length = scan.nextInt();
            int odd = 0;
            int oddC = 0;
            int even = 0;
            for(int i=0;i<length;i++){
                int val = scan.nextInt();
                if(val%2 != 0){
                    odd++;
                }else if(val%2 == 0 && (val/2)%2 != 0){
                    oddC++;
                }else{
                    even++;
                }
            }
            int maxFrequency = 0;
            if(odd >= oddC && odd >= even){
                maxFrequency = odd;
            }
            else if(oddC >= odd && oddC >= even){
                maxFrequency = oddC;
            }else{
                maxFrequency = even;
            }
            System.out.println(maxFrequency);
        } 
    // int[] arr = new int[length];
            // Map<Integer,Integer> set = new HashMap<>();
            // for(int i=0;i<length;i++){
            //     int val = scan.nextInt();
            //     val = Math.abs(val-2);
            //     if(set.containsKey(val)){
            //         set.put(val,set.get(val)+1);
            //     }else{
            //         set.put(val,1);
            //     }
            // }
            // for(int k : set.keySet()){
            //     if(set.get(k) > maxFrequency){
            //         maxFrequency = set.get(k);
            //     }
            // }
    }
}
