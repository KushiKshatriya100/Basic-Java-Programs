package daapack;
/*4. Median of Two Sorted Arrays
Attempted
Hard
Topics
Companies
Given two sorted arrays nums1 and nums2 of size m and n respectively, return the median of the two sorted arrays.

The overall run time complexity should be O(log (m+n)).

 

Example 1:

Input: nums1 = [1,3], nums2 = [2]
Output: 2.00000
Explanation: merged array = [1,2,3] and median is 2.
Example 2:

Input: nums1 = [1,2], nums2 = [3,4]
Output: 2.50000
Explanation: merged array = [1,2,3,4] and median is (2 + 3) / 2 = 2.5.
 

Constraints:

nums1.length == m
nums2.length == n
0 <= m <= 1000
0 <= n <= 1000
1 <= m + n <= 2000
-106 <= nums1[i], nums2[i] <= 106
 */

 
// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.lang.Math.*;
class KnapSack {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro\n");
        KnapSack m1 = new KnapSack();
        int a[]={1,3};
        int b[]={2};
        System.out.println(m1.findMedianSortedArrays(a,b));
    }


    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m=nums1.length,n=nums2.length;
        if((m>=0 && m<=1000) && (n>=0 && n<=1000) && (((m+n)>=1) && ((m+n)<=2000))){
        int temp[]=new int[m+n];
        int i=0,j=0,k=0;
        if(nums1[i]<nums2[j]){
            
            temp[k++] = nums1[i++];
        }
        else{
            temp[k++] = nums2[j++];
        }
        while(i<m || j<n){
            if(i==m){
                while(j<n){
                    temp[k++]=nums2[j++];
                }
            }else if(j==n){
                while(i<m){
                    temp[k++]=nums1[i++];
                }
            }else if(nums1[i]==nums2[j]){
                if(!(nums1[i]==temp[k-1])){
                    temp[k++]=nums1[i++];
                    j++;
                }else{
                    i++; j++;
                }
            }else if(nums1[i]<nums2[j]){
                if(!(nums1[i]==temp[k-1])){
                    temp[k++]=nums1[i++];
                }else{
                    i++;
                }
            }else{
                if(!(nums2[j]==temp[k-1])){
                    temp[k++]=nums2[j++];
                }else{
                    j++;
                }
            }
        }
        for(int l=0; l<temp.length; l++){
            System.out.println(temp[l]+" ");
        }
        int midInd=(int)Math.floor(((temp.length-1)/2));
        if((temp.length)%2==0){
            double median = (double)(temp[midInd]+temp[midInd+1])/2;
            return median;
        }else{
            double median = temp[midInd];
            return median;
        }
        }
        return 0;

    }
}
