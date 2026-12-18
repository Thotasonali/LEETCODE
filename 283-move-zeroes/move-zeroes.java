class Solution {
    public void moveZeroes(int[] nums) {
        //here we are using 2 variable i,j 
        //i take cares of slowly traversing and maintains to swap zeores
        //j take cares to find non zeros
        int n=nums.length;
        int i=0;
        int j=0;
        int temp =0;
        while(j<n){
            if(nums[j]==0) j++;
            else {
                temp =nums[i];       //i     j
                nums[i]=nums[j];//     1,     0>0>
                nums[j]=temp;
                j++;i++;
            }

            
        }
        
        
    }
}