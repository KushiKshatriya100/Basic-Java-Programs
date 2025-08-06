// /*Sliding Window */
// public class Program4 {
//     public static void main(String args[]){
//         int array[]={5,3,6,7,3,1,3,5,1,4,3,2,19,5,6,7,5,4,4,3,9,1};
//         int winsize=4;
//         int max=array[0];
//         int sosa[]= new int[array.length-winsize+1];   
//         for(int i=0; i<(array.length+1)-winsize; i++){    //10+1-4=7
//             int sum=0; 
//             for(int j=i; j<(i)+winsize; j++){              //i=5 , 5-1+4=9               
//                 sum=sum+array[j];
//             }
//             sosa[i]=sum;
//             if(max<sum){
//                 max=sum;
//             }
            
//         }
//         for(int i=0; i<sosa.length; i++){
//             System.out.print(sosa[i]+" ");
//         }
//         System.out.print("\nThe maximum subarray value is : " + max ) ;
//     }
// }



/*Sliding Window */
public class Program4 {
    public static void main(String args[]){
        int array[]={5,3,6,7,3,1,3,5,1,4,3,2,19,5,6,7,5,4,4,3,9,1};
        int winsize=4; 
        int current=0; 
        for(int i=0; i<winsize; i++){
            current= current+ array[i];
        }
        int max = current;
        for(int i=1; i<(array.length+1)-winsize; i++){    //10+1-4=7
            System.out.print(current+" ");
            current = current-array[i-1]+array[i-1+winsize];
            if(current>max){
                max=current;
            }
        }
        System.out.println();
        System.out.print("\nThe maximum subarray value is : " + max ) ;
    }
}
