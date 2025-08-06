import java.util.ArrayList;
public class Program2 {
    public static void main(String args[]){
        ArrayList<Integer> set= new ArrayList<>();
        int arr[]= {5,4,0,3,1,6,2};
        int k=0; 
        set.add(arr[k]);
        do{
            k++;
            set.add(arr[set.get(k-1)]);
        }while(set.get(k)!=arr[0]);
       
        // int k=0;
        // set.add(arr[k]);
        // k++;
        // do{
        //     set.add(arr[set.get(k-1)]);
        //     k++;
        // }while(set.get(k-1)!=arr[0]);

        for(int i : set){
            System.out.print(i);
        }
    }

}
