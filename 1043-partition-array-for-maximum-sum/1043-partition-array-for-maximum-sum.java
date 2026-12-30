class Solution {
    public int ans(int nums[], int i, int n, int k, int dp[]){
        if(i==n){
            return 0;
        }
        if(dp[i] != -1){
            return dp[i];
        }
        int curr = -1;
        int max = Integer.MIN_VALUE;
        for(int j =i; j<n && j-i+1<=k; j++){
            curr = Math.max(curr, nums[j]);
            int size = j-i+1;
            int temp = size*curr + ans(nums, j+1, n, k, dp);
            max = Math.max(max, temp);
        }
        return dp[i]=max;
    }
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int n = arr.length;
        int dp[] = new int[n];
        Arrays.fill(dp, -1);
        return ans(arr, 0, n, k, dp);
    }
}