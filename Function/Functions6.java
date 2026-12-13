package Function;
import java.util.*;
public class Functions6{
    public static void checkEvenOrOdd(int n){
        if(n%2==0){
            System.out.println(n+" is a Even Number.");
            return;
        }
        else{
            System.out.println(n+" is a Odd Number.");
        }
}
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("n=");
    int n=sc.nextInt();
    checkEvenOrOdd(n);

}
}