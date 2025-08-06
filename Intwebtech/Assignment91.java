/*Write a program to enter fourn one dimensional array of different size having unordered elements now create another array which contains elements of four arrays in ascending order withour any duplicate.*/

public class Assignment91 {

    public void sort(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            int x = arr[i];
            for (int j = i + 1; j < arr.length; j++) {
                if (x > arr[j]) {
                    int temp = arr[j];
                    arr[j] = x;
                    x = temp;
                }
            }
            arr[i] = x;
        }
    }

    public int duplicateCount(int arr[],int count) {
        count =0;
       for (int i = 1; i < arr.length; i++) {
            if (arr[i] == arr[i - 1]) {
                count++;
            } 
        }
       return count;
    }

    public void duplicate(int a[], int b[]) {
        int k = 0;
        b[k] = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] == a[i - 1]) {

            } else {
                k++;
                b[k] = a[i];
            }
        }

    }

    public int mergeArray(int a[], int b[], int c[] , int s) {
        int left[] = new int[(a.length)+1];
        int right[] = new int[(b.length)+1];
        
        for(int i=0; i<a.length; i++){left[i]=a[i];}
        for(int i=0; i<b.length; i++){right[i]=b[i];}

        left[a.length] = Integer.MAX_VALUE;
        right[b.length] = Integer.MAX_VALUE;

        int size = a.length + b.length;

        int j = 0, k = 0;
        for (int i = s; i <(size)+s; i++) {
            if(left[j]<=right[k]){
                c[i]=left[j];
                j++;
            }
            else {
                c[i] = right[k];
                k++;
            }
        }
        s=(size)-s;
        return s;
    }
    public static void main(String args[]){
        Assignment91 obj = new Assignment91();

        int arr1[] = { 3, 1, 4, 6, 3, 7, 6, 6, 3,98 ,3,2,4,5,6,5,4,34,22,222,456,343,21122,23,43,54,67,12,901, 3, 7, 8 };
        int arr2[] = { 3, 4, 5, 6, 7, 12, 11, 42, 64, 77, 42, 23 };
        int arr3[] = { 44, 1, 23, 45, 3, 54, 65, 54, 55, 44 };
        int arr4[] = { 44, 1, 12, 3, 4, 5, 6, 65, 6, 23, 45, 3, 54, 65, 54, 55, 44 };

        int s1=arr1.length,s2=arr2.length,s3=arr3.length,s4=arr4.length;
        int s=s1+s2+s3+s4;

        System.out.println("The size is : "+s);

        int merge[] = new int[s];
        s=0;
        s=obj.mergeArray(arr1,arr2,merge,s);
        obj.mergeArray(arr3, arr4, merge, s);

        for(int i=0; i<merge.length; i++){
            System.out.print(merge[i]+" ");
        }
        System.out.println();
        obj.sort(merge);
        for(int i=0; i<merge.length; i++){
            System.out.print(merge[i]+" ");
        }

        int count = 0;
        count=obj.duplicateCount(merge, count);

        int finArray[] = new int[merge.length-count];
        obj.duplicate( merge,finArray);

        System.out.println();
        for(int i=0; i<finArray.length; i++){
            System.out.print(finArray[i]+" ");
        }

        
    }
    
}
