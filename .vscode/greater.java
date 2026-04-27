import java.util.Scanner;

public class greater {

    public static void gre(int a, int b){

        if(a > b){
            System.out.print("A is greater");
        }
        else{
            System.out.print("B is  greater");
        }
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a :");
        int a = sc.nextInt();
        System.out.print("Enter b :");
        int b = sc.nextInt();

        gre(a, b);


        sc.close();
    }
}
