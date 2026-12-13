package String;
import java.util.Scanner;
public class Strings {
    public static void main(String[] args){
        // String name = "Alice";
        // String fullname = "Mark Zuckerberg";
        // String sentence = "My name is Alice";
        Scanner sc = new Scanner(System.in);
        // System.out.print("Enter your name: ");
        // String a = sc.nextLine();
        // System.out.println("Hi " + a);

        //Concatenation:
        // String firstname = "Alex";
        // String lastname = "Hales";
        // System.out.println(firstname + " " +  lastname);

        // //Length of string
        // // System.out.println(firstname.length());

        // //CharAt Function;
        // for(int i = 0; i < firstname.length(); i++){
        //     System.out.println(firstname.charAt(i));
        // }
        // Compare:
        //s1 > s2 : +ve value
        //s1 == s2 : 0
        //s1 < s2 : -ve value 
        //  String name1 = "David";
        //  String name2 = "David1";
        // if(name1.compareTo(name2) == 0){
        //     System.out.println("String are equal");
        // }
        //  else {
        //     System.out.println("String are not equal");
        // }
        // if(name1 == name2){
        //     System.out.println("String are equal");
        // }
        //  else {
        //     System.out.println("String are not equal");

        // }
        // if(new String("Alice") == new String("Alice")){
        //     System.out.println("String are equal");
        // }
        //  else {
        //     System.out.println("String are not equal");

        // }
        //String Slicing:
        String sentence = "My name is Micheal";
        String name = sentence.substring(11);
        System.out.println(name);
    }

}
