//Task : To Create Limited Object of a Class
import java.util.Scanner;
class Demo{
    int a,b;
    static int count =0;
    Demo(){
        if(count<5){
            this.a=0;
            this.b=0;
            count++; 
        }
        else{
            System.out.println("You can't to create more object ");
        }
    }
    Demo(int a ,int b){
        if(count<2){
            this.a=a;
            this.b=b;
            System.out.println("Demo,The Sum of a and b is : " + (a+b));
            count++;
        }
        else{
            System.out.println("You can't to create more object ");
        }
    }
    public String toString(){
        return "The Sum of a and b is : "+ (a+b);
    }

}
public class Assignment13 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter how many Objects you want to create : ");
        int num= sc.nextInt();
        Demo ArrayDemo[] = new Demo[num];
        int i=0,a,b;
        while(i<ArrayDemo.length){
            System.out.println("Enter the number a and b : ");
            a= sc.nextInt();
            b= sc.nextInt();
            ArrayDemo[i] = new Demo(a,b);
            i++;
        }
        
    }
}
