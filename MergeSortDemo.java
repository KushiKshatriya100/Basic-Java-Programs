import java.util.Scanner;
public class MergeSortDemo {
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello i am khushi!");
        int len = 6;
        Demo d1 = new Demo(len);
        d1.set(sc);
        d1.display();
        d1.MergeSort(0, len-1);
        d1.display();
        sc.close();
        
    }
}
class Demo{
    int arr[];
    public Demo(){
        arr = new int[0];
    }
    public Demo(int len){
        arr = new int[len];
    }

    public void set(Scanner sc){
        System.out.println("Enter the element in the array : ");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }
    }
    
    public void display() {
        System.out.println("Displayed Array : ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
    public void MergeSort(int start , int end){
        if(start<end){
            int mid = (start + end)/2;
            MergeSort(start, mid);
            MergeSort(mid+1, end);
            Merge(start,mid,end);
        }
    }
    public void Merge(int start , int mid , int end){
        int temp [] = new int[end-start+1];
        int left = start;
        int right = mid+1;
        int k=0;
        while(left<=mid && right<=end){
            if(arr[left]<=arr[right])
                temp[k++] = arr[left++];
            else    
                temp[k++] = arr[right++];
        }
        while(left<=mid)
            temp[k++] = arr[left++];
        while(right<=end)
            temp[k++] = arr[right++];
        for (int i = 0; i < temp.length; i++) {
            arr[start + i] = temp[i];
        }

    }
}

