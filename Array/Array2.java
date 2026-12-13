package Array;
import java.util.Scanner;
public class Array2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array(n):");
        int n = sc.nextInt();
        int numbers[] = new int[n];
        for (int i = 0; i < n; i++){
            System.out.print("Enter number " + (i + 1) + ":");
            numbers[i] = sc.nextInt();
            
        }
        for (int i = 0; i < n; i++){
        System.out.print(numbers[i] + " ");
    }

    }

    
}
