import java.util.Scanner;

public class PrintNameUsingFunctions {

    public static void printMyName(String name){
        System.out.println(name);
        return;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the name : ");
        String name = sc.nextLine();
        printMyName(name);   // Function ko call kiya

        sc.close();
    }
}
