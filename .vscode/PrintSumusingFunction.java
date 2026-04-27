import java.util.Scanner;

public class PrintSumusingFunction {

    public static int sum(int a,int b){
        int add = a+b;
        return add;
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a : ");
        int a = sc.nextInt();
        System.out.print("Enter b : ");
        int b = sc.nextInt();

        int add = sum(a, b);
        System.out.println("Sum of Two numbers : "+ add);

        sc.close();
    }
}
