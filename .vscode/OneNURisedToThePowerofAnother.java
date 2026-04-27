import java.util.Scanner;

public class OneNURisedToThePowerofAnother {

    public static int power(int x, int n){

        int ans = 1;

        for(int i=1;i<=n;i++){
            ans = ans*x;
        }
        return ans;
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x : ");
        int x = sc.nextInt();
        System.out.print("Enter n : ");
        int n = sc.nextInt();

        int ans = power(x, n);
        System.out.print("Result : " + ans);;

        sc.close();
    }
}
