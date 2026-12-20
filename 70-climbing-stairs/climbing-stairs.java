class Solution {
    public int climbStairs(int n) {
        // we can run 1st step in 1 way
        //at 2nd step we have 2 ways ( 1+1. ,  2)
        //at 3rd step we have (1+2 ,1+1+1 , 2+1, )
        //at 4th step we have (1+2+1,1+1+1+1,2+1+1,1+1+2 ,2+2)
        //at 5th step we have (1+2+1+1, 1+1+1+1+1 , 2+1+1+1, 1+1+2+1, 2+2+1, // 1+2+2 , 1+1+1+2, 2+1+2  )
        // we have 2 ways either 1 or 2 at 1st step theres only 1 possibilityy and at 2nd step 2 ways 
        //at 3rd step we have either 1 or 2 to choose and with the previous choice ( so prev choice + present 2ways(1,2))
        int[] dp=new int[n+1];
        if (n==1)return 1;
        if(n==2) return 2;
        dp[1]=1;
        dp[2]=2;//if we dont write the base case without knowing length we cant define directly dp[2] at cond length is 1

        for(int i=3;i<=n;i++){
            dp[i]=dp[i-1]+dp[i-2];
        }
        return dp[n];
    }
}