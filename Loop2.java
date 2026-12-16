import java.util.Scanner;
/*public class Loop2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.print( "Odd : " );
        for(int i=1; i<=n; i++){
            if(i % 2 !=0){
                System.out.print(i + " ");
            }
        }
        System.out.print( "" );

        System.out.print( "Even : " );
        for(int i=1; i<=n; i++){
            if(i % 2 == 0){
                System.out.print(i + " ");
            }
        }
    }
}*/



public class Loop2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
       String odd ="";
       String even ="";
        for(int i=1; i<=n; i++){
            if(i % 2 !=0){
                odd += i + " ";
            }
            else{
                even += i + " ";
            }
        }
        System.out.print("Even : " + even);
        System.out.print("Odd : " + odd);
    }
}