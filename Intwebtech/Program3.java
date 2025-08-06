// import java.util.ArrayList;
// import java.lang.*;
// public class Program3 {
//     public static void main(String args[]){
//         ArrayList<Integer> set = new ArrayList<>();
//         int arr[] = {5,4,0,3,1,6,2};
        
//         int k=0;
//         set.add(arr[k]);

//         while(true){
//             int j = arr[k];
//             if(j>=set.size()){
//             set.add(j);
//             }
//             k=j;
//             if(set.get(k)==set.get(0)){
//                 break;
//             }

//         }
        
//         for(int i : set){
//             System.out.print(i + " ");
//         }
        
    
//     }
// }



import java.util.ArrayList;
import java.util.HashSet;

public class Program3 {
    public static void main(String args[]) {
        ArrayList<Integer> set = new ArrayList<>();
        int arr[]= {5,4,0,3,1,6,2};
        //int arr[]= {0,1,2};
        int k=0,j=1; 
        set.add(arr[k]);
        do{
            
            k++;
            set.add(arr[set.get(k-1)]);
        }while(set.get(k)!=arr[0]);
        
        for(int i : set){
            System.out.print(i);
        }
        System.out.println("The Value of k is : "+ ((set.size())-1));

    }
}



