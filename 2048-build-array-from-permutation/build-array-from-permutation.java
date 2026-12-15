class Solution {
    public int[] buildArray(int[] nums) {
        //here we are going through the array and adding updated values in the new array  the elements previously on same array
        //int[] ans = new int[nums.length];
        int n=nums.length;
        for (int i=0;i<n;i++){
            nums[i]=nums[i] + (n* (nums[nums[i]]%n));

        }
        for (int i=0;i<n;i++){
            nums[i]=nums[i]/n;

        }
        return nums;
    }
}