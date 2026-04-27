import java.util.Scanner;

public class FactorialUsingFunctions {

    public static void factorial(int n){

        if(n < 0){
            System.out.print("Invalid Number");
            return;
        }

       int fact = 1;
        for(int i=1;i<=n;i++){
          fact = fact*i;
        }
        System.out.print("The factorial is : "+ fact);
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a n : ");
        int n = sc.nextInt();

        factorial(n);

        sc.close();
    }
}
