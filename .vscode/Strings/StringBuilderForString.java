public class StringBuilderForString {
    public static void main(String[] args) {
        
        StringBuilder sb = new StringBuilder("Tony");
        System.out.println(sb);

        // char at index 0
        System.out.println(sb.charAt(0));

        // set char at index 0
        sb.setCharAt(2, 'p');
        System.out.println(sb);

        // Insert function
        sb.insert(2, 'S');
        System.out.println(sb);

        // delete the extra 'S'
        sb.delete(2,4);
        System.out.println(sb);

        // Append means add in last
        sb.append("e"); // str = str + "e";
        sb.append("l"); // str = str + "l";
        sb.append("l");
        sb.append("o");
        System.out.println(sb);
    }
}
