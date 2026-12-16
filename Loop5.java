import java.util.Scanner;
public class Loop5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int factorial = 1;
        for(int i=1;i<=n;i++){
            factorial = factorial * i;
        }
        System.out.print(factorial + " ");
    }
}
