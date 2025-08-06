/*Task: Write a program to enter n numbers form user from using console and display minimum and maximum among given numbers without using and any array to store n numbers */
import java.util.Scanner;
public class ClassTest1 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int min,max,n,num;
        System.out.println("Enter the total number of Element by which you want to find maximum and minimum");
        n= sc.nextInt();
        System.out.println("Enter Numbers");
        num = sc.nextInt();
        min=num;
        max=num;
        for(int i=1; i<n; i++){
            num=sc.nextInt();
            if(num>max)
                max=num;
            if(num<min)
                min=num;

        }
        System.out.println("Minimum Number is : " + min);
        System.out.println("Maximum Number is : " + max);


    }
}
