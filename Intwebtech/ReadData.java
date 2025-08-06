import java.util.*;
public class ReadData{
    public static void main(String s[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Data:");
        String data= sc.next();
        if((s[0]).equals(data)){
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }
    }
}