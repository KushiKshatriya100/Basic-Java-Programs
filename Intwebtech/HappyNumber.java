import java.util.HashSet;
class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> set = new HashSet<>();
        while(n!=1 && !(set.contains(n))){
            set.add(n);
            n=sumOfSquare(n);
        }
        return n==1;
    }

    private int sumOfSquare(int n){
        int sum =0;
        while (n != 0) {
            int rem = n % 10;
            sum += rem * rem;
            n /= 10;
        }
        return sum;
    }
}
public class HappyNumber {
    public static void main(String args[]){
        Solution s = new Solution();
        int n =19;
        System.out.println(s.isHappy(n));
         n =2;
        System.out.println(s.isHappy(n));
    }
}


/*class Main {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        int rem,res=0,n=125,temp=n;
        boolean flag=false;
        if(n>=1 && n<=2147483647){
        do{
            do{
            rem=n%10;
            res=res+(rem*rem);
            n=n-rem;
            n=n/10;
            }while(n!=0);
            System.out.println(n+ " " + rem + " " + res);
            n=res;
            res=0;
            System.out.println(n+ " " + rem + " " + res);
            if(n==1){
                flag=true;
                break;
            }
        }while(n!=temp);
        }
        if(flag){
            System.out.println(flag);
        }
        else{
            System.out.println(flag);
        }
       
        
    }
} */