/*Assignment 1
 * Write a Program to read n values in the form of numbers from Command line and Display Average,Sum,Minimum ,and Maximum amount all n values. 
 * // System.out.println(Integer.parseInt(s[0])); //Both are Valid
 */
public class Assignment1 {
    float average(int a[] , int n){
        int sum=0;
        for(int i=0; i<n; i++){
            sum= sum + (a[i]);
        }
        float avg=sum/n;
        return avg;
    }
    int addition(int a[] ,int n){
        int sum=0;
        for(int i=0; i<n; i++){
            sum= sum + (a[i]);
        }
        return sum;
    }
    int minimum(int a[] , int n){
        int min=a[0];
        for(int i=0; i<n; i++){
            if(min>a[i]){
                min=a[i];
            }
        }
        return min;
    }
    int maximum(int a[],int n){
        int max=a[0];
        for(int i=0; i<n; i++){
            if(max<a[i]){
                max=a[i];
            }
        }
        return max;
    }
    public static void main(String s[]){
        Assignment1 obj=new Assignment1();
        int n=s.length;
        int a[]=new int[n];
        for(int i=0; i<n; i++){
            a[i]=Integer.parseInt(s[i]);
        }
       
        System.out.println("The Average is : "+ obj.average(a,n));
        System.out.println("The Sum is : "+ obj.addition(a,n));
        System.out.println("The Minimum is : "+ obj.minimum(a,n));
        System.out.println("The Maximum is : "+ obj.maximum(a,n));
        
    }
}
