import java.util.Scanner;

public class CountPosiNegaZeroEntered {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int positive = 0;
        int negative = 0;
        int zero = 0;
        char choice;

        do{
            System.out.print("Enter number :");
            int number = sc.nextInt();
             
            if(number > 0){
                 positive++;
            }
            else if(number == 0){
                  zero++;
            }
            else{
                negative++;
            }
            System.out.print("Do you want to continue? (Y/N): ");
            choice = sc.next().charAt(0);
        }

        while(choice == 'Y' || choice == 'y');

        System.out.println("Positive count :"+ positive);
        System.out.println("Negative count :" + negative);
        System.out.println("Zero count :" + zero);

        sc.close();
    }
}
