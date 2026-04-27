import java.util.Scanner;

public class uniquepath {

    static int countWays(int i,int j,int n){

        if(i >= n || j >= n){
            return 0;
        }

        if(i == n-1 && j == n-1){
            return 1;
        }

        int rightWays = countWays(i, j+1, n);
        int downWays = countWays(i+1, j, n);

        return rightWays+downWays;
    }

    static void solve(int n){
        int ans = countWays(0,0,n); 
        System.out.println("The number of Ways are : " + ans);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        solve(n);

        sc.close();
    }
}
