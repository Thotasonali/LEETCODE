class Solution {
    public int[] buildArray(int[] nums) {
        //here we are going through the array and adding updated values in the new array  the elements 
        int[] ans = new int[nums.length];
        for (int i=0;i<nums.length;i++){
            ans[i]=nums[nums[i]];

        }
        return ans;
    }
}