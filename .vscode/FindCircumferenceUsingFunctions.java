import java.util.Scanner;

public class FindCircumferenceUsingFunctions {

    public static void circumference(int r){

        double pi = 3.14;
        double circumfece = 2*pi*r;
        System.out.print(circumfece);
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter r : ");
        int r = sc.nextInt();

        circumference(r);

        sc.close();
    }
}
