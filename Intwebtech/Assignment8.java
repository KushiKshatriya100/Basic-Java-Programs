/*Create a two dimensional Array and Find out the Sum of each Diagonal Elements */
import java.util.Scanner;

public class Assignment8 {
    int sum;
    Assignment8(){
        this.sum =sum;
    }
    int sumDiagonal(int arr[][]){
        
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                if(i==j){
                    sum+=arr[i][j];
                }
            }
        }
        return sum;
    }
    public String toString(){
        return "The Summation of the Diagonal elements of the Array : " + sum;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        Assignment8 as = new Assignment8();
        System.out.println("Enter the Size of Row and Column");
        int n=sc.nextInt();
        int Matrix[][]=new int[n][n];
        System.out.println("Enter Values : ");
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                System.out.print("Matrix["+i+"]["+j+"] => ");
                Matrix[i][j] = sc.nextInt();
            }
        }
        as.sumDiagonal(Matrix);
        System.out.println(as);
        System.out.println("Thankyou");
    }
}
