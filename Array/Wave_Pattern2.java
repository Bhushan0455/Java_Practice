package Array;
import java.util.Scanner;

public class Wave_Pattern2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no. of rows: ");
        int n = sc.nextInt();
        System.out.print("Enter the no. of columns: ");
        int m = sc.nextInt();
        int [][] arr = new int[n][m];


        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                arr[i][j] = sc.nextInt();
            }
        }

        
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        // System.out.println("=========================================");
        // for(int i = 0; i < n; i++){
        //     if(i % 2 != 0){
        //     for(int j = m - 1; j >= 0; j--){
        //         System.out.print(arr[i][j] + " ");
        //         }
        //     }else{
        //         for(int j = 0; j < m; j++){
        //         System.out.print(arr[i][j] + " ");
        //         }
        //     }
        // }


        // System.out.println("=========================================");
        // for(int j = 0; j < m; j++){
        //     if(j % 2 != 0){
        //     for(int i = n - 1; i >= 0; i--){
        //         System.out.print(arr[i][j] + " ");
        //         }
        //     }else{
        //         for(int i = 0; i < m; i++){
        //         System.out.print(arr[i][j] + " ");
        //         }
        //     }
        // }

        
    }
}
