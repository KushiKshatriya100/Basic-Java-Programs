package daapack;
class SortingQuick{
    public void quickSort(int a[],int down,int up){
        if(down<up){
            int mid=partition(a,down,up+1);
            quickSort(a,down,mid-1);
            quickSort(a,mid+1,up);
        }
    }
    public int partition(int a[],int down,int up){
        down=0;
        up=a.length-1;
        int x=a[down];
            while(down<=up){
                while(a[down]<=x){
                    down++;
                }
                while(a[up]>x){
                    up--;
                }
                if(down<=up){
                    int temp = a[down];
                    a[down]=a[up];
                    a[up]=temp;
                }
            }
            int temp=a[up];
            a[up]=a[0];
            a[0]=temp;
            return up;
    }
}
public class QuickSort {
    public static void main(String args[]){
        int array[]={24,10,86,12,19,72,50,18,20,81};
        for(int i=0; i<array.length; i++){
            System.out.print(array[i] + " ");
        }
        System.out.println();
        SortingQuick s= new SortingQuick();
        s.quickSort(array,0,array.length-1);
        for(int i=0; i<array.length; i++){
            System.out.print(array[i] + " ");
        }
    }
}
