import java.util.*;
import java.util.Scanner;

public class GcdOfTwoNum {
    public static int Gcdfind(int num1, int num2){

        while(num2 != 0){
            int remainder = num1 % num2;
            num1 = num2;
            num2 = remainder;
        }

        return num1;
    }

    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number1 : ");
        int num1 = sc.nextInt();
        System.out.println("Enter number2 : ");
        int num2 = sc.nextInt();

        int ans = Gcdfind(num1, num2);

        System.out.println("GCD is : " + ans);
        
        sc.close();
    }
}