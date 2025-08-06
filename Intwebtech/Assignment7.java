/*Write a program to create a two Dimensional Array and display position of every element having value as zero. */
import java.util.Scanner;

public class Assignment7 {
    public void zeroPosition(int arr[][]){
        
        System.out.println("The Zero's in the Given Array is at the Following Position : ");
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                if(arr[i][j]==0){
                    System.out.print("["+i+" "+j+"] ");
                }
            }
        }
        
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        Assignment7 as = new Assignment7();
        System.out.println("Enter the Size of Row and Column");
        int n,m;
        n=sc.nextInt();
        m=sc.nextInt();
        int Matrix[][]=new int[n][m];
        System.out.println("Enter Values : ");
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                System.out.print("Matrix["+i+"]["+j+"] => ");
                Matrix[i][j] = sc.nextInt();
            }
        }
        as.zeroPosition(Matrix);
        System.out.println("Thankyou");
    }
}
