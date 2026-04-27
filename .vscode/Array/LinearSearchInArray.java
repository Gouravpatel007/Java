import java.util.Scanner;

public class LinearSearchInArray {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int number[] = new int[n];

        for(int i=0;i<n;i++){
            System.out.print("Enter number : ");
            number[i] = sc.nextInt();
        }
        
        System.out.print("Enter a number to search x : ");
        int x = sc.nextInt();
        for(int i=0;i<n;i++){

            if(number[i] == x){
                System.out.println("x found at index : " + i);
            }
        }

        sc.close();
    }
}
