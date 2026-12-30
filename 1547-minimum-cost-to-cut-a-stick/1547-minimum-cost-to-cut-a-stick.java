class Solution {
    public int ans(int nums[], int i, int j, int dp[][]){
        if(i>j){
            return 0;
        }
        if(dp[i][j] != -1){
            return dp[i][j];
        }
        int max = Integer.MAX_VALUE;
        for(int k = i; k<=j; k++){
            int ans = ans(nums, i, k-1, dp) + ans(nums, k+1, j, dp) + nums[j+1]-nums[i-1];
            max = Math.min(max, ans);
        }
        return dp[i][j] = max;
    }
    public int minCost(int n, int[] cuts) {
        int m = cuts.length;
        Arrays.sort(cuts);
        int nums[] = new int[m+2];
        for(int i =1; i<=m; i++){
            nums[i] = cuts[i-1];
        }
        nums[m+1] = n;
        int dp[][] = new int[m+2][m+2];
        for(int i =0; i<m+2; i++){
            Arrays.fill(dp[i], -1);
        }
        return ans(nums, 1, m, dp);
    }
}