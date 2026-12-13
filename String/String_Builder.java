package String;
public class String_Builder {
    public static void main(String[] args ){
        StringBuilder sb = new StringBuilder("David");
        // System.out.println(sb);

        //char at index 0:
        // System.out.println(sb.charAt(0));

        //set char at index 0
        // sb.setCharAt(0, 'M');
        // System.out.println(sb);

        //add character in string:
        // sb.insert(0, 'Z');
        // System.out.println(sb);

        //delete any character/substring in a string:
        // sb.delete(0, 1);
        // System.out.println(sb);

        StringBuilder sb1 = new StringBuilder();
        sb1.append('e');
        sb1.append('l');
        sb1.append('l');
        sb1.append('o');
        System.out.println(sb1);

        System.out.println(sb1.length());
        for (int i = sb1.length() - 1; i >= 0; i--){
            System.out.print(sb1.charAt(i));
        }
    }
    
}
