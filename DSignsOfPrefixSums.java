import java.util.*;
public class DSignsOfPrefixSums {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int testCases  = scan.nextInt();
        for(int j=0;j<testCases;j++){
            int n = scan.nextInt();
            scan.nextLine();
            String s = scan.nextLine();
            boolean b = false;
            if(s.charAt(0) == '0' || s.contains("00")){
                System.out.println("-1");
                continue;
            }else if(s.contains("+-") || s.contains("-+")){
                if(s.contains("+--+") || s.contains("-++-")){
                    System.out.println("3");
                }else{
                    System.out.println("2");
                }
            }else{
                for(int i=0;i<s.length();i++){
                    if(i%2 == 0){
                        if(s.charAt(i) == '0'){
                            b = true;
                            break;
                        }
                    }
                }
                if(b){
                    System.out.println("2");
                }else{
                    System.out.println("1");
                }
            }

        }   
    }
}
