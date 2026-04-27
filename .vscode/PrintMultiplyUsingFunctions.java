import java.util.Scanner;

public class PrintMultiplyUsingFunctions {

    public static int multiplication(int a, int b){
        return a*b;
    }
    public static void main(String[] args) {
        
        Scanner sc =  new Scanner(System.in);

        System.out.print("Enter a : ");
        int a = sc.nextInt();
        System.out.print("Enter b : ");
        int b = sc.nextInt();

        System.out.println("Multiplication of Two numbers are : " + multiplication(a, b));
        
        sc.close();
    }
}
