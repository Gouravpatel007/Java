import java.util.Scanner;

public class StringExist {
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

          for(int j=0;j<n;j++){
             System.out.print("*\n");
             for(int i=j-n;i>j;i--){
                System.out.print("*");
             }
            }

        sc.close();
    }
}