import java.util.Scanner;
public class AMooLanguageSchool{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int testCases = scan.nextInt();
        for(int j=0;j<testCases;j++){
            int n = scan.nextInt();
            int k = scan.nextInt();
            scan.nextLine();
            String s = scan.nextLine();
            boolean[] b = new boolean[n/k];
            for(int i=0;i<s.length();i++){
                if(s.charAt(i) == '0'){
                    b[i/k] = true;
                }
            }
            int minCount = 0;
            for(int i=0;i<b.length;i++){
                if(b[i] == false){
                    minCount++;
                }
            }
            System.out.println(minCount);
        }
    }
}