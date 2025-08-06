public class Assignment9 {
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
        int k = 0, count = 0;
        b[k] = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] == a[i - 1]) {

            } else {
                k++;
                b[k] = a[i];
            }
        }

    }

    public int mergeArray(int a[], int b[], int c[], int s) {
        int size = a.length + b.length;
        int j = 0, k = 0;
        for (int i = s; i < (size + s)-1; i++) {
            if(a[j]<=b[k]){
                c[i]=a[j];
                j++;
            }
            else {
                c[i] = b[k];
                k++;
            }
        }
        // for(int i=0; i<(size + s)-1; i++){
        //     System.out.print(c[i] + " "); 
        // }
        s=(size+s)-1;
        return s;
    }

    public static void main(String args[]) {
        Assignment9 as = new Assignment9();
        System.out.println("Welcome");
        int arr1[] = { 3, 1, 4, 6, 3, 7, 6, 6, 3,98 ,23,43,54,67,12,901, 3, 7, 8 };
        int arr2[] = { 3, 4, 5, 6, 7, 12, 11, 42, 64, 77, 42, 23 };
        int arr3[] = { 44, 1, 23, 45, 3, 54, 65, 54, 55, 44 };
        int arr4[] = { 44, 1, 12, 3, 4, 5, 6, 65, 6, 23, 45, 3, 54, 65, 54, 55, 44 };

        int s1,s2,s3,s4;
        s1=arr1.length;
        s2=arr2.length;
        s3=arr3.length;
        s4=arr4.length;

        int size = s1 + s2 + s3 + s4 ;
        int mainArray[] = new int[size];

        as.sort(arr1);
        as.sort(arr2);
        as.sort(arr3);
        as.sort(arr4);

        for (int i = 0; i < s1; i++) {
            System.out.print(arr1[i] + " ");
        }
        System.out.println();
        for (int i = 0; i < s2; i++) {
            System.out.print(arr2[i] + " ");
        }
        System.out.println();
        for (int i = 0; i < s3; i++) {
            System.out.print(arr3[i] + " ");
        }
        System.out.println();
        for (int i = 0; i < s3; i++) {
            System.out.print(arr4[i] + " ");
        }

        int c=0;

        System.out.println();
        System.out.print(s1 + " ");
        System.out.print(s2 + " ");
        System.out.print(s3 + " ");
        System.out.print(s4 + " ");


        int n1,n2,n3,n4;
        n1=as.duplicateCount(arr1,c);
        n2=as.duplicateCount(arr2,c);
        n3=as.duplicateCount(arr3,c);
        n4=as.duplicateCount(arr4,c);

        System.out.println();
        System.out.print( n1 + " ");
        System.out.print( n2 + " ");
        System.out.print( n3 + " ");
        System.out.print( n4 + " ");


        int arrd1[] = new int[s1 - n1 + 1];
        int arrd2[] = new int[s2 - n2 + 1];
        int arrd3[] = new int[s3 - n3 + 1];
        int arrd4[] = new int[s4 - n4 + 1];

        arrd1[s1 - n1]=Integer.MAX_VALUE;
        arrd2[s2 - n2]=Integer.MAX_VALUE;
        arrd3[s3 - n3]=Integer.MAX_VALUE;
        arrd4[s4 - n4]=Integer.MAX_VALUE;

        System.out.println();
        System.out.print(arrd1.length + " ");
        System.out.print(arrd2.length + " ");
        System.out.print(arrd3.length + " ");
        System.out.print(arrd4.length + " ");


        as.duplicate(arr1, arrd1);
        as.duplicate(arr2, arrd2);
        as.duplicate(arr3, arrd3);
        as.duplicate(arr4, arrd4);


        System.out.println();
        for (int i = 0; i < arrd1.length; i++) {
            System.out.print(arrd1[i] + " ");
        }
        System.out.println();
        for (int i = 0; i < arrd2.length; i++) {
            System.out.print(arrd2[i] + " ");
        }
        System.out.println();
        for (int i = 0; i < arrd3.length; i++) {
            System.out.print(arrd3[i] + " ");
        }
        System.out.println();
        for (int i = 0; i < arrd4.length; i++) {
            System.out.print(arrd4[i] + " ");
        }
        

        int s=0;
        System.out.println();
        as.mergeArray(arrd1, arrd2, mainArray, s);
        System.out.println();
        for(int i=0; i<mainArray.length; i++){
            System.out.print(mainArray[i]+" ");
        }
        System.out.println();
        s= as.mergeArray(arrd3, arrd4, mainArray, s);
        System.out.println();
        for(int i=0; i<s-1; i++){
            System.out.print(mainArray[i]+" ");
        }

        System.out.println();
        int count=0;
        count = as.duplicateCount(mainArray,count);
        int finArray[] = new int[mainArray.length-(count)];
        as.duplicate(mainArray, finArray);
        for(int i=0; i<finArray.length-2; i++){
            System.out.print(finArray[i]+" ");
        }
        
        //as.duplicate(arrd3, arrd4);

        // for (int i = 0; i < arrd1.length; i++) {
        // System.out.println(arrd1[i] + " ");
        // }

        // as.mergeArray(arrd1, arrd2, mainArray, 0);
        // as.mergeArray(arrd3, arrd4, mainArray, (arrd1.length + arrd2.length));

        // for (int i = 0; i < size; i++) {
        // System.out.println(mainArray[i] + " ");
        // }

        // System.out.println();
        // for (int i = 0; i < s1; i++) {
        // System.out.print(arr1[i] + " ");
        // }
        // System.out.println();
        // for (int i = 0; i < s2; i++) {
        // System.out.print(arr2[i] + " ");
        // }
        // System.out.println();
        // for (int i = 0; i < s3; i++) {
        // System.out.print(arr3[i] + " ");
        // }
        // System.out.println();
        // System.out.println("The length is : " + as.duplicate(arr1));
        // as.duplicate(arr2);
        // int len = as.duplicate(arr3);

        // System.out.println("The length " + len);
        // for (int i = 0; i < s3 - len; i++) {
        // System.out.print(arr3[i] + " ");
        // }
    }
}
