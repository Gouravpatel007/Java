import java.util.*;

public class SolidRectangle {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n : ");
        int n = sc.nextInt();
        System.out.print("Enter m : ");
        int m = sc.nextInt();

        // Outer loop
        for(int i=0;i<n;i++){
            // Inner Loop
            for(int j=0;j<=n;j++){
                System.out.print("*");
            }
            System.out.print("\n");
        }

        sc.close();
    }
}
