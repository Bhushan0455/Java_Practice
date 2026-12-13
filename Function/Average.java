package Function;
import java.util.*;
public class Average{
    public static float calculateAverage(int a,int b,int c){
        float avg = (a+b+c)/3;
        return avg;
    }
}
public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("a=");
        int a = sc.nextInt();
        System.out.print("b=");
        int b = sc.nextInt();
        System.out.print("c=");
        int c = sc.nextInt();
        float avg = calculateAverage(a,b,c);
        System.out.println("Average of a,b,c is"+avg);
}