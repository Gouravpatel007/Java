import java.util.*;

public class eachloop {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n size : ");
        int n = sc.nextInt();
        int arr[] = new int[n];

        for(int i=0;i<n;i++){
            System.out.print("Enter numbers : ");
            arr[i] = sc.nextInt();
        }

        System.out.println();
        for(int val : arr){
            System.out.print(val + " ");
        }
        System.out.println();
      sc.close();
    }
}
