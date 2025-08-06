package recursionpack;

class NegativeNumberException extends Exception{
    String msg;
    public NegativeNumberException(String msg){
        super(msg);
    }
}
public class Factorial {
    private static int fact=1;
    public static int factorial(int num){
        try{
            if(num<0) throw new NegativeNumberException("Number is Negative!");
        }catch(NegativeNumberException e){
            System.out.println("The Exception is : " + e);
            return -1;
        }
            if(num==1)
                return fact;
                fact *= num;
            return factorial(num-1);
    }
    public static void main(String args[]){
        System.out.println("Hello it's me!");
        System.out.println("The factorial of the given number is  : "  + factorial(6));

    }   
}
