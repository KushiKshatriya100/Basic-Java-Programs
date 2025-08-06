package daapack;
class driverManager{
    public int Max(int a[]){
        int h=a[0],i,c=0;
        for(i=0; i<a.length; i++){
            if(h<a[i]){
                h=a[i];
            }
        }
        while(h>0){
            c++;
            h/=10;
        }
        return c;
    }
    public int digit(int n, int x){
        int b=0; 
        while(x>=1){
            b=n%10;
            x--;
        }
        return b;
    }
    public int[] Radix(int arr[]){
        return arr;
    }
}

public class RadixSort {
    public static void main(String args[]){

    }    
}
