class Solution {
    public int ans(int nums[], int i, int j, int dp[][]){
        if(i>j){
            return 0;
        }
        if(dp[i][j] != -1){
            return dp[i][j];
        }
        int max = Integer.MIN_VALUE;
        for(int k =i; k<=j; k++){
            int temp = ans(nums, i, k-1, dp) + ans(nums, k+1, j, dp) + nums[i-1]*nums[k]*nums[j+1];
            max = Math.max(max, temp);
        }
        return dp[i][j] = max;
    }
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int arr[] = new int[n+2];
        for(int i =1; i<n+1; i++){
            arr[i] = nums[i-1];
        }
        arr[0] =1;
        arr[n+1] = 1;
        int dp[][] = new int[n+2][n+2];
        for(int i =0; i<=n+1; i++){
            Arrays.fill(dp[i], -1);
        }
        return ans(arr, 1, n, dp);
    }
}