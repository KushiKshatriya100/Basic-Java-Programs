import java.util.Arrays;

public class Program6 {
    public int[] sorting(int arr[]){
        Arrays.sort(arr);
        return arr;
    }
    public static void main (String args[]){
        System.out.println("Hello i am khushi kshatriya");
        int arr[] = {4,3,5,6,8};
        Program6 pg = new Program6();
        pg.sorting(arr);
        for(int val : arr){
            System.out.print(val + " ");
        }
    }  
}
