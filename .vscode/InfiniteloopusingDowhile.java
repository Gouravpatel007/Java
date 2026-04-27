import java.util.Scanner;

public class InfiniteloopusingDowhile {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        do{
           System.out.println("Enter a number: ");
           int x = sc.nextInt();

           if(x == -1){
            break;
           }
        }
        while(true);

        sc.close();
    }
}
