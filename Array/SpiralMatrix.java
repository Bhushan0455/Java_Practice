package Array;
import java.util.Scanner;

public class SpiralMatrix{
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
        System.out.println();
        int minr = 0;
        int maxr = n - 1;
        int minc = 0;
        int maxc = m - 1;
        int tel = m*n;
        int count = 0;
        while(count < tel){
            //Printing minimum row
            for(int j = minc; j <= maxc && count < tel; j++){
                System.out.print(arr[minr][j] + " ");
                count++;
            }
            minr++;

            //Printing maximum column
            for(int i = minr; i <= maxr && count < tel; i++){
                System.out.print(arr[i][maxc] + " ");
                count++;
            }
            maxc--;

            //Printing maximum row
            for(int j = maxc; j >= minc && count < tel; j--){
                System.out.print(arr[maxr][j] + " ");
                count++;
            }
            maxr--;

            //Printing minimum column
            for(int i = maxr; i >= minr && count < tel; i--){
                System.out.print(arr[i][minc] + " ");
                count++;
            }
            minc++;

        }
    }
}
