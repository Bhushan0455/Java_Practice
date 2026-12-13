package Function;
import java.util.*;
public class Functions7{
    public static void printTable(int n){
        int table=1;
       for(int i=1;i<=10;i++){
        table=n*i;
        System.out.println(table);
          
       }
}
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("n=");
    int n=sc.nextInt();
    printTable(n);

}
}
