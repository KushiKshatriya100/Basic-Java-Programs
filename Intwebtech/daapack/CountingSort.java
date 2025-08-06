// package daapack;
// class CountingSort{
//     int min,max,size;
//     CountingSort(){
//         min=0;
//         max=0;
//         size=0;
//     }
//     public void MaxMin(int a[]){
//         min=a[0];max=a[0];
//         for(int i=1;i<a.length; i++){
//             if(min>a[i]){min=a[i];}
//             if(max<a[i]){max=a[i];}
//         }
//         size=max-min+1;
//     }
//     public void sort(int a[],int n,int min,int max){
//         int c[]=new int[n];
//         for(int i=0; i<n; i++){
//             c[i]=0;
//         }
//         for(int i=0; i<a.length; i++){
//             c[a[i]-min]++;
//         }
//         for(int i=0;i<n; i++){
//             System.out.print(c[i]+" ");
//         }
//         for(int i=1; i<size; i++){
//             c[i]=c[i]+c[i-1];
//         }
//         System.out.println();
//         for(int i=0;i<size; i++){
//             System.out.print(c[i]+" ");
//         }
//         int ind=a.length-1;
//         int temp[]=new int[a.length];
//         while(ind>=0){
//             temp[c[a[ind]-min]-1]=a[ind];
//             c[a[ind]-min]--;
//             ind--; 
//         }
//         for(int i=0;i<n; i++){
//             System.out.print(c[i]+" ");
//         }
//         System.out.println();
//         for(int i=0; i<a.length; i++){
//             a[i]=temp[i];
//             System.out.print(a[i]+" ");
//         }
//     }

//     public static void main(String args[]){
//         CountingSort c1 = new CountingSort();
//         int arr[]={6,5,4,3,2,9,2,9,8,6,7,3,2,4,2,3,1,2,1};
//         c1.MaxMin(arr);
//         System.out.println(c1.min+ " " + c1.max +" "+ c1.size);
//         c1.sort(arr,c1.size,c1.min,c1.max);
//     }
// }


package daapack;
class CountingSort{
    int min,max,size;
    CountingSort(){         //Initialize max min size with zero
        min=0;
        max=0;
        size=0;
    }
    public void MaxMin(int a[]){           //find maximum and minimum value of the array
        min=a[0];max=a[0];
        for(int i=1;i<a.length; i++){
            if(min>a[i]){min=a[i];}
            if(max<a[i]){max=a[i];}
        }
        size=max-min+1;
    }
    public int[] sort(int a[],int size,int min,int max){
        int c[]=new int[size];
        for(int i=0; i<size; i++){
            c[i]=0;
        }
        for(int i=0; i<a.length; i++){
            c[a[i]-min]++;
        }
        for(int i=1; i<size; i++){
            c[i]=c[i]+c[i-1];
        }
        int ind=a.length-1;
        int temp[]=new int[a.length];
        while(ind>=0){
            temp[c[a[ind]-min]-1]=a[ind];
            c[a[ind]-min]--;
            ind--; 
        }
        for(int i=0; i<a.length; i++){
            a[i]=temp[i];
        }
        return a;
    }

    public static void main(String args[]){
        CountingSort c1 = new CountingSort();
        int arr[]={6,5,4,3,2,9,2,9,8,6,7,3,2,4,2,3,1,2,1};
        c1.MaxMin(arr);
        arr=c1.sort(arr,c1.size,c1.min,c1.max);
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
