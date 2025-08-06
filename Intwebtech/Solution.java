// import java.util.HashMap;
// public class Solution{
//     public static void main(String args[]){
//         System.out.println("Hello");
//         String str = "III";
//         Solution s = new Solution();
//         System.out.println(s.romanToInt(str));
//     }
//     public int romanToInt(String s) {
//         int total=0;
//         HashMap<Character,Integer> RomNum = new HashMap<>();
//         RomNum.put('I',1);
//         RomNum.put('V',5);
//         RomNum.put('X',10);
//         RomNum.put('L',50);
//         RomNum.put('C',100);
//         RomNum.put('D',500);
//         RomNum.put('M',1000);
//         int i=0,j=1;
//         while(i<s.length()){
//             if(RomNum.get(s.charAt(j))>RomNum.get(s.charAt(i))){
//                 total+=RomNum.get(s.charAt(j))-RomNum.get(s.charAt(i));
//                 i++;
//                 j++;
//             }
//             else {
//                 total += RomNum.get(s.charAt(i));
//                 i++;
//             }
        
//         }
        
//         return total;
//     }
// }

// Online Java Compiler
// Use this editor to write, compile and run your Java code online


import java.lang.Math.*;
class Solution {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro\n");
        Solution m1 = new Solution();
        int a[]={1,2,3,4};
        int b[]={2};
        a=m1.runningSum(a);
        for(int i=0; i<a.length;i++){
            System.out.print(a[i]+" ");
        }
    }


    public int[] runningSum(int[] nums) {
        int sum=0;
        if(nums.length>=1 && nums.length<=1000){
        for(int i=0; i<nums.length; i++){
                sum+=nums[i];
                if(sum<=(int)Math.pow(-10,6) || sum>=(int)Math.pow(10,6) ){
                nums[i]=sum;
                System.out.print(nums[i]);
                }
            
            else{
                return nums;
            }
        }
        }
        return nums;
    }
}