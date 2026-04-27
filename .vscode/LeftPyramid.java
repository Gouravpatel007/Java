import java.util.Scanner;

public class LeftPyramid {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n : ");
        int n = sc.nextInt();

        // Outer Loop
        for(int i=0;i<n;i++){
            for(int j=i;j>=0;j--){
                System.out.print("*");
            }
            System.out.print("\n");
        }

        sc.close();
    }
}
