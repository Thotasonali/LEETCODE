class Solution {
    //6. Pattern to remember
//This is called the running counter pattern.
/*2. Why your logic works
You are maintaining two different variables:
- count — How many consecutive ones have we encountered currently?
- maxcount — What is the largest consecutive count we have encountered so far?
When you encounter a zero, you reset count, but you don't reset maxcount. This allows you to remember the previous longest sequence.*/

    public int findMaxConsecutiveOnes(int[] nums) {
        int count=0;
        int maxcount=0;
        for(int i=0;i<nums.length;i++){
           
            if(nums[i]==1){
                count++;
                maxcount=Math.max(count,maxcount);
            }
            else{
                count=0;
            }
            
        }
        return maxcount;
        
    }
}