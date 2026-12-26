package array;

import java.util.Arrays;

    class Solution {
    public int majorityElement(int[] nums) {
         Arrays.sort(nums);
return nums[nums.length/2];
// int freq = 0;
//         int ans=0;
//         for (int i = 0; i < nums.length; i++) {
//             if (freq == 0) {
//                 ans = nums[i];
//             }
//             if (ans == nums[i]) {
//                 freq++;
//             } else {
//                 freq--;
//             }
//         }
//         return ans;
 }
 }
 public class majorityElement{
    public static void main(String[] args){
      int[] arr = {4,4,3,2,4};
      Solution obj = new Solution();
      int ans = obj.majorityElement(arr);
      System.out.println(ans);
    }
}
