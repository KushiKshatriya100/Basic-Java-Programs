package daapack;
import java.math.*;
class Sorting{
    public void mergeSort(int a[], int low , int high){
        if(low<high){
            int mid =(int)Math.floor(((low+high)/2));
            mergeSort(a,low,mid);
            mergeSort(a,mid+1,high);
            merge(a,low,mid,high);
        }
    }
    public void merge(int a[],int low,int mid,int high){
        int h=low;
        int i=low;
        int j=mid+1;
        int b[] = new int[a.length];
        while((h<=mid) && (j<=high)){
            if(a[h]<a[j]){
                b[i]=a[h];
                h=h+1;
            }
            else{
                b[i]=a[j];
                j=j+1;
            }
            i=i+1;
        }
        if(h>mid){
            for(int k=j; k<high; k++){
                b[i]=a[k];
                i=i+1;
            }
        }
        else{
            for(int k=h; k<mid; k++){
                b[i]=a[k];
                i=i+1;
            }
        }
        for(int k=low; k<high; k++){
            a[k]=b[k];
        }
    }
}
public class MergeSort{
    public static void main(String args[]){
        int array[]={3,2,5,6,7,8,9,1,3,5,4};
        for(int i=0; i<array.length; i++){
            System.out.print(array[i] + " ");
        }
        System.out.println();
        Sorting s= new Sorting();
        s.mergeSort(array,0,array.length-1);
        for(int i=0; i<array.length; i++){
            System.out.print(array[i] + " ");
        }
    }
}