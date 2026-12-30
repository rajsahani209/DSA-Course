class Solution {
    public String ans(String s){
        String rev = "";
        int n = s.length();
        for(int i =0; i<n; i++){
            rev = s.charAt(i) + rev;
        }
        return rev;
    }
    public int minInsertions(String s) {
        int n = s.length();
        String s2 = ans(s);
        int m = s2.length();
        int dp[][] = new int[n+1][m+1];
        for(int i = n-1; i>=0; i--){
            for(int j =m-1; j>=0; j--){
                if(s.charAt(i)==s2.charAt(j)){
                    dp[i][j] = 1 + dp[i+1][j+1];
            }
            else{
                int t1 = dp[i+1][j];
                int t2 = dp[i][j+1];
                dp[i][j] = Math.max(t1, t2);
            }
                }
        }
        return n - dp[0][0];
    }
}