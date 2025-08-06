public class DuplicateRemoveMergeSort {
  
    public int[] sort(int a[],int b[]){
        int c[]=new int[a.length+b.length];
        int left[]=new int[a.length+1];
        int right[] = new int[b.length+1];
        for(int i=0; i<a.length; i++){
            left[i]=a[i];
        }
        for(int i=0; i<b.length; i++){
            right[i]=b[i];
        }
        left[a.length]=Integer.MAX_VALUE;
        right[b.length]=Integer.MAX_VALUE;
        
        
        int i=0,j=0,k=0;
        if(a[i]<b[j]){
            c[k++]=a[i++];
        }else{
            c[k++]=b[j++];
        }
        while(i<left.length-1 || j<right.length-1){
            if(left[i]==right[j]){
                if(!(left[i]==c[k-1])){
                    c[k]=left[i];
                    i++;j++;k++;
                }
                else{
                    i++;j++;
                }
            }
            else if(left[i]<right[j]){
                if(!(left[i]==c[k-1])){
                    c[k]=left[i];
                    i++;k++;
                }
                else{
                    i++;
                }
            }
            else{
                if(!(right[j]==c[k-1])){
                    c[k]=right[j];
                    j++;k++;
                }
                else{
                    j++;
                }
            }
        }
        for(int l=0; l<k; l++){
            System.out.print(c[l]+" ");
        }
        return c;
    }
    public static void main(String args[]){
        int a[]={1,1,2,2,3,3,4,5,8,56,90,101};
        int b[]={1,1,1,2,3,3,4,7,12,44,78};
        int c[]=new int[a.length+b.length];
        DuplicateRemoveMergeSort m1 = new DuplicateRemoveMergeSort();
        m1.sort(a,b);
    }
}


// https://khushikshatriya.github.io/LibraryManagementSystem/
// https://github.com/KhushiKshatriya/LibraryManagementSystem.git
// https://github.com/KhushiKshatriya/LibraryManagment.git
