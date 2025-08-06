package daapack;
public class InsertionSort{
    public static void main(String args[]){
        int arr[] = {3,1,2,7,8,4,5,9};
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println(" ");
        int x=arr[0],j=0;
        for(int i=1; i<arr.length; i++){
            x=arr[i];
            j=i-1;
            while(j>=0 && arr[j]>x){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=x;
            
        }
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }
}