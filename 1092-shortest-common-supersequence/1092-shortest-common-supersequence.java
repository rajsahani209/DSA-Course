class Solution {
    public String shortestCommonSupersequence(String str1, String str2) {
        int n = str1.length();
        int m = str2.length();
        int dp[][] = new int[n+1][m+1];
        for(int i =n-1; i>=0; i--){
            for(int j = m-1; j>=0; j--){
                if(str1.charAt(i)==str2.charAt(j)){
                    dp[i][j] = 1 + dp[i+1][j+1];
                }
                else{
                    dp[i][j] = Math.max(dp[i+1][j], dp[i][j+1]);
                }
            }
        }
        int p = 0;
        int q = 0;
        StringBuilder sb = new StringBuilder();
        while(p<n && q<m){
            if(str1.charAt(p)==str2.charAt(q)){
                sb.append(str1.charAt(p));
                p++;
                q++;
            }
            else if(dp[p+1][q]>dp[p][q+1]){
                sb.append(str1.charAt(p));
                p++;
            }
            else{
                sb.append(str2.charAt(q));
                q++;
            }
        }
        while(p<n){
                sb.append(str1.charAt(p));
                p++;
        }
        while(q<m){
                sb.append(str2.charAt(q));
                q++;
        }
        return sb.toString();
    }
}