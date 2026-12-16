import java.util.Scanner;
public class Loop4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;//DECLARED 
        for(int i=1;i<=n;i++){
            sum = sum + i;
        }
        System.out.print(sum + " ");
    }
}
