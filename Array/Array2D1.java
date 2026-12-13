package Array;
import java.util.Scanner;

public class Array2D1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows:");
        int rows = sc.nextInt();
        System.out.print("Enter the number of columns:");
        int cols = sc.nextInt();
        int mat_A[][] = new int[rows][cols];
        
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                System.out.print("Enter the element: ");
                mat_A[i][j] = sc.nextInt();
            }
        }
        System.out.print("Enter the number to search:");
        int x = sc.nextInt();

        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                if (mat_A[i][j] == x){
                    System.out.println(x + " found at index " + i +"," + j);
                }
            }
        }
    }
    
}
