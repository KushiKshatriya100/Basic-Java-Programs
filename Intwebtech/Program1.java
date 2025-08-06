import java.util.ArrayList;
class Calculation{
    public void sort(int arr[]){
        int min,temp;
        for(int i=0; i<arr.length; i++){
            min=arr[i];
            for(int j=i+1; j<arr.length; j++){
                if(min>arr[j]){
                    temp = min;
                    min = arr[j];
                    arr[j] = temp;
                }
            }
            arr[i]=min;
        } 
    }   
    public void duplicate(int arr1[]){
        ArrayList<Integer> al = new ArrayList<>();
        ArrayList<Integer> a2 = new ArrayList<>();
        int j=0,count=1,i=1;
        for(i=1; i<arr1.length; i++){
            if(arr1[i]==arr1[i-1]){
                count++;
                
            }
            else{
                al.add(count);
                a2.add(arr1[i-1]);
                j++;
                count=1;
            }
        }
        al.add(count);
        a2.add(arr1[i-1]);
        for(int k : a2 ){
            System.out.print(k + " ");
        }
        System.out.println("\nNow Print");
        for(int k : al ){
            System.out.print(k + " ");
        }
        
    }
}
public class Program1 {
    
    public static void main(String args[]){
        Calculation cg = new Calculation();
        int arr[] = {2,1,5,1,7,1,3,4,9,4,2,2,1,2,11,11,23,12,43,25,1,6,2,3,3,3,3,3,3,1,1,1,1,1,2,2,3,0,4,5,5,5,16,4,3};
        for(int i=0; i<arr.length; i++){ 
            System.out.print(arr[i]+" ");
        }
        System.out.println("\nLength : " + arr.length);
        cg.sort(arr);
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        int count[] = new int[arr.length];

        
        System.out.println("\nThe Count of Duplicate Array is : ");
        cg.duplicate(arr);
    } 
}



/*//Big Integer ##HackerRank##
Learn to handle huge integers using Java Biginteger class.
//Actually this is the Hacker Rank BigInteger problem in which via a String 
//With the help of BigInteger we can calculate a large number of integer values addition multiplication everything 
import java.math.BigInteger;
import java.util.Scanner;
public class Program1{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String s1 = sc.next();
        System.out.print(s1);
        String s2 = sc.next();
        System.out.print(s2);
        String s3 = sc.next();
        System.out.print(s3);
        BigInteger bigInt1 = new BigInteger("123456789012345678901234567890");
        BigInteger bigInt2 = new BigInteger("987654321098765432109876543210");
        BigInteger sum = bigInt1.add(bigInt2);
        BigInteger diff = bigInt1.subtract(bigInt2);
        BigInteger product = bigInt1.multiply(bigInt2);
        BigInteger quotient = bigInt1.divide(bigInt2);
        BigInteger remainder = bigInt1.remainder(bigInt2);
        System.out.println("BigInteger Sum" + sum);
        System.out.println("BigInteger diff" + diff);
        System.out.println("BigInteger product" + product);
        System.out.println("BigInteger quotient" + quotient);
        System.out.println("BigInteger remainder " + remainder);
    }
}

*/