import java.util.Scanner;
// 1111524202055
public class BExitOrder{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int start = 0;
        int end = 10;
        for(int i=1;i<=n;i++){
            int val = scan.nextInt();
            if(!(val >= start && val <= end)){
                System.out.println("No");
                return;
            }
            if(i%10 == 0){
                start += 10;
                end += 10;
            }
        }
        System.out.println("Yes");
    }
}