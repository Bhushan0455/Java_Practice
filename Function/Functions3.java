package Function;
import java.util.*;
public class Functions3{
    public static int printMultiplictaion(int a,int b){
        int Mul=a*b;
        return Mul;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("a=");
        int a=sc.nextInt();
        System.out.print("b=");
        int b=sc.nextInt();
        int Mul=printMultiplictaion(a,b);
        System.out.println("Multiplication of a and b is "+Mul);

        
    }
}
    

