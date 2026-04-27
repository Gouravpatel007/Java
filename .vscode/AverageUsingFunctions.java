import java.util.Scanner;

public class AverageUsingFunctions {

    public static int average(int a,int b,int c){

        int sum = a+b+c;
        System.out.print(sum/3.0);
        return sum;
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number a : ");
        int a = sc.nextInt();
        System.out.print("Enter number b : ");
        int b = sc.nextInt();
        System.out.print("Enter number c : ");
        int c = sc.nextInt();

        average(a, b, c);
        // System.out.println(sum);

        sc.close();
    }
}
