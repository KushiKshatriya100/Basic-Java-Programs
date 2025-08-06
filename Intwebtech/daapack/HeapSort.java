package daapack;
import java.util.Scanner;
public class HeapSort {
    public void insert(int h[], int ele){
        int i=0;
        h[i]=ele;
        int s=1;
        i=i+1;
        while(s>0){
            int f=(int)Math.floor((s-1)/2);
            if(h[s]>h[f]){
                int temp =h[s];
                h[s]=h[f];
                h[f]=temp;
                s=f;
            }
            else{
                s--;
            }
           
        }
        
        for(int j=0; j<i; j++){
            System.out.println(h[i] + " ");
        }
    }     
    public static void main(String args[]){
        HeapSort obj = new HeapSort();
        int n=5; 
        int heap[] = new int[5];
        Scanner sc = new Scanner(System.in);
        for(int i=0;i<n;i++){
            System.out.println("Enter a number");
            int x = sc.nextInt();
            obj.insert(heap,x);
        }
        
    }
}
