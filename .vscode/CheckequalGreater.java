import java.util.Scanner;

public class CheckequalGreater {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        if(a == b){
            System.out.print("equal");
        }
        else if(a < b){
            System.out.print("B is greater");
        }
        else{
            System.out.print("A is greater");
        }

        sc.close();
    }
}
