/*Write a program to exchange element of single dimension array according to given condition
 * (i) First Element and last element average then subtract by this first and last element one by one and store their own place at the first and last place .
 */

public class Assignment10 {
    public static void main(String args[]){
        float array[] = {4,6,8,2,9,1,5};
        int low = 0;
        int high = array.length-1;
        while(low<=high){       //06,15,24,33
            float avg=(array[low]+array[high])/2;
            array[low++]=array[low]-avg;
            array[high--]=array[high]-avg;
        }
        // while(low<array.length){
        //     System.out.print(array[low]+" ");
        //     low++;
        // }
        for(int i=0; i<array.length; i++){
            System.out.print(array[i] + " ");
        }
    }
}
