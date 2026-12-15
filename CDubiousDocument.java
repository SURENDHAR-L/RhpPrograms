import java.util.*;
class CDubiousDocument{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] common = new int[26];
        scan.nextLine();
        for(int j=0;j<n;j++){
            String s = scan.nextLine();
            // System.out.println(s);
            int[] arr = new int[26];
            for(int i=0;i<s.length();i++){
                if(j==0) common[(s.charAt(i)-'a')]++;
                arr[(s.charAt(i)-'a')]++;
            }
            for(int i=0;i<26;i++){
                common[i] = Math.min(common[i],arr[i]);
            }
        }
        for(int i=0;i<26;i++){
            while(common[i] > 0){
                System.out.print((char)('a'+i));
                common[i]--;
            }
        }
    }
}