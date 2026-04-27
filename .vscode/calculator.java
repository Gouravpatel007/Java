import java.util.*;

public class calculator {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first number : ");
        int a = sc.nextInt();
        System.out.print("Enter the second number : ");
        int b = sc.nextInt();
        
        int add = a+b;
        int sub = a-b;
        int mul = a*b;
        int div = a/b;
        
        System.out.println("For Addition press 1");
        System.out.println("For Subtraction press 2");
        System.out.println("For multiplication press 3");
        System.out.println("For Division press 4");

        int button = sc.nextInt();

        switch(button){
            case 1:
                System.out.println("The Additon is : " + add);
                break;
            case 2:
                System.out.println("The Subtraction is : " + sub);
                break;
            case 3: 
                System.out.println("The multiplication is : " + mul);
                break;
            case 4: 
                System.out.println("The Division is : " + div);
                break;
            
            default:
                System.out.println("Invalid choice");
        }


       sc.close();
    }
}
