import java.util.Scanner;

public class SumofallOddNumberFrom1ton {

    public static void sum(int n){
        
        int sum = 0;

        for(int i=1;i<=n;i++){
            if(i%2 == 1){
               sum = sum+i;
            }
        }

        System.out.print(sum);


    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n number : ");
        int n = sc.nextInt();

        sum(n);
        sc.close();
    }
}
