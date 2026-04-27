import java.util.Scanner;

public class AcceSingleCharactinString {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first name : ");
        String firstname = sc.next();
        System.out.println("Enter last name : ");
        String lastname = sc.next();

        String fullname = firstname + "@" + lastname;

        System.out.println(fullname.length());

        // charAt
        for(int i=0;i<fullname.length();i++){
            System.out.println(fullname.charAt(i));
        }
        
     sc.close();
    }
}
