/*Write a program to display all instance variables value without using any (.) Operator or any Explicit Method Call */

public class Assignment4 {
    int a,b,c;
    Assignment4(){
        this.a=0;
        this.b=0;
        this.c=0;
    }
    Assignment4(int a,int b,int c){
        this.a=a;
        this.b=b;
        this.c=c;
    }
    @Override
    public String toString(){
        return "a => "+ a +", b => "+ b +", c => " + c;
    }
    public static void main(String s[]){
        Assignment4 as = new Assignment4();
        Assignment4 as1 = new Assignment4(15,16,17);
        System.out.println(as);
        System.out.println(as1);
    }
}
