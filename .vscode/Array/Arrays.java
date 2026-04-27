import java.util.Scanner;

public class Arrays {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of subjects :");
        int n = sc.nextInt();

        int numbers[] = new int[n];

        for(int i=0;i<n;i++){
            System.out.print("Enter marks : ");
            numbers[i] = sc.nextInt();
        }

        System.out.println("Marks entered:");
        for(int i=0;i<n;i++){
            System.out.println(numbers[i]);
        }

        sc.close();
    }
}
