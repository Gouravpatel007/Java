import java.util.Scanner;

public class Substring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String sentence = sc.nextLine();
        // String name = sentence.substring(18, sentence.length());

        String name = sentence.substring(0,6);

        System.out.println(name);

        sc.close();
    }
}
