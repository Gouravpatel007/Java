import java.util.Scanner;

public class StringCompare {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        String name1 = sc.next();
        String name2 = sc.next();

        // 1 s1 > s2  : +ve value
        // 2 s1 == s2 : 0
        // 3 s1 < s2  : -ve value

        // if(name1.compareTo(name2) == 0){
        //    System.out.println("Strings are equal");
        // }
        // else{
        //     System.out.println("Strings are not equal");
        // }


            if(new String("Tony") == new String("Tony")){
                System.out.println("Strings are equal");
            }
            else{
                System.out.println("Strings are NOT equal");
            }

        sc.close();
    }
}
