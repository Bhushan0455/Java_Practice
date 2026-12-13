package Pattern;
import java.util.*;
public class Pattern{
    public static void main(String[] args) {

        //Pattern 1:
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the no. rows(n):");
        // int n = sc.nextInt();
        // System.out.println("Enter the no. of stars to be printed in a row(m):");
        // int m = sc.nextInt();
        // for (int i=1;i<=n;i++){
        //     for(int j=1;j<=m;j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        //Pattern 2:
        // int n=4;
        // int m=5;
        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=m;j++)
        //     if(i==1 || j==1 || i==n || j==m){
        //         System.out.print("*");
        //     }
        //     else{
        //         System.out.print(" ");
        //     }
        //     System.out.println();
        // }

        //Pattern 3:
        // int n=4;
        //for(int i=1;i<=n;i++){
        //   for(int j=1;j<=i;j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        //    }

        //Pattern 4:
        //     int n=4;
        //    for(int i=n;i>=1;i--){
        //     for(int j=1;j<=i;j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        //    }
    
        //Pattern 5:
        int n=4;
        for( int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for( int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}