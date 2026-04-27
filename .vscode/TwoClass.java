import java.util.Scanner;

public class TwoClass {

    public void display(){
       System.out.println("No arg method");
    }

    public void display(String name){
       System.out.println("The name is: "+ name);
    }
    public static void main(String[] args) {

        // Scanner sc = new Scanner(System.in);
        // String name = sc.nextLine();

        TwoClass e = new TwoClass();
        e.display();
        e.display("Gourav");


        // sc.close();
    }
}
