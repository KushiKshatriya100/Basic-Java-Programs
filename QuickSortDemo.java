//do this later
public class QuickSortDemo{
    public static void main(String[] args) {
        System.out.println("hello world!");
    }
}
class Demo{
    int a[];
    public Demo(){
        a = new int[0];
    }
    public Demo(int len){
        a = new int[len];
    }
    public void partition(int start , int end){
        if(start<end){
            int mid = (start + end)/2;
            QuickSort(a ,start, partition, end);
        }
    }
    public void QuickSort(int a[], int start, int partition , int end){

    }
}