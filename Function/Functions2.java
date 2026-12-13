package Function;
import java.util.*;
public class Functions2{
    public static int printSum(int a,int b){
        int sum=a+b;
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("a=");
        int a=sc.nextInt();
        System.out.print("b=");
        int b=sc.nextInt();
        int sum=printSum(a,b);
        System.out.println(sum);

        
    }
}