import java.util.Scanner;

public class Vote {

    public static void eligible(int age){

        if(age > 18){
            System.out.print("vote for eligible");
        }
        else{
            System.out.print("Not eligible");
        }
    }
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter age : ");
        int age = sc.nextInt();

        eligible(age);

        sc.close();
    }
}
