class Sorting{
    public void partition(int arr[] ,int start, int end ){
        if(start<end){
            int mid = (start + (end-start))/2;
            partition(arr,start,mid);
            partition(arr,mid+1,end);
            merge(arr,start,mid,end);
        }
    }
    public void merge(int arr[], int start, int mid , int end){
        int n1=mid-start+1;
        int n2 = end-mid;
        int left[] = new int[n1+1];
        int right[] = new int[n2+1];
        for(int i=0; i<n1; i++){
            left[i] = arr[start+ i];
        }
        for(int j=0; j<n2; j++){
            right[j] = arr[j+mid]; 
        }
        left[n1+1]=Integer.MAX_VALUE;
        right[n2+1]=Integer.MIN_VALUE;
        int i=0,j=0;
        for(int k=start; k<end; k++){
            if(left[i]<=right[j]){
                arr[k]=left[i];
                i++;
            }
            else{
                arr[k]=right[j];
                j++;
            }
        }
    }
}
public class MergeSort {
    public static void main(String args[]){
        Sorting s1 = new Sorting();
        int arr[]={2,4,3,1,5,7,6,8,9};
        System.out.println("The Size of the array is : "+ arr.length);
        s1.partition(arr,0 , arr.length);
    }

}
