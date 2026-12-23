class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        int ans[][] = new int[n][n];
        for(int i =0; i<n; i++){
            Arrays.fill(ans[i], Integer.MAX_VALUE);
            ans[i][i] = 0;
        }
        for(int i =0; i<edges.length; i++){
            int u = edges[i][0];
            int v = edges[i][1];
            int w = edges[i][2];
            ans[v][u] = w;
            ans[u][v] = w;
        }
        for(int k =0; k<n; k++){
            for(int i =0; i<n; i++){
                for(int j =0; j<n; j++){
                    if(ans[i][k] != Integer.MAX_VALUE && ans[k][j] != Integer.MAX_VALUE){
                        ans[i][j] = Math.min(ans[i][j], ans[i][k] + ans[k][j]);
                    }
                }
            }
        }
        int city = -1;
        int min = Integer.MAX_VALUE;
        for(int i=0; i<n; i++){
            int count = 0;
            for(int j =0; j<n; j++){
                if(i != j && ans[i][j]<=distanceThreshold){
                    count++;
                }
            }
             if(count<=min){
                    min = count;
                    city = i;
                }
        }
        return city;
    }
}