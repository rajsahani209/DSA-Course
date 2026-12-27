class Solution {
    public int ans(String s1, String s2, int i, int j, int dp[][]){
        if(i==s1.length()){
            return 0;
        }
        if(j==s2.length()){
            return 0;
        }
        if(dp[i][j] != -1){
            return dp[i][j];
        }
        if(s1.charAt(i)==s2.charAt(j)){
            return dp[i][j]=1 + ans(s1, s2, i+1, j+1, dp);
        }
        else{
            int t1 = ans(s1, s2, i+1, j, dp);
            int t2 = ans(s1, s2, i, j+1, dp);
            return dp[i][j] =  Math.max(t1, t2);
        }
    }
    public int longestCommonSubsequence(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        int dp[][] = new int[n][m];
        for(int i =0; i<n; i++){
            Arrays.fill(dp[i], -1);
        }
        return ans(s1, s2, 0, 0, dp);
    }
}