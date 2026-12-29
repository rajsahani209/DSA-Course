class Solution {
    int rank[];
    int parent[];
    public int find(int u){
        if(u==parent[u]){
            return u;
        }
        return parent[u] = find(parent[u]);
    }
    public void union(int u, int v){
        int pu = find(u);
        int pv = find(v);
        if(pu==pv){
            return;
        }
        if(rank[pu]>rank[pv]){
            parent[pv] = pu;
        }
        else if(rank[pu]<rank[pv]){
            parent[pu] = pv;
        }
        else{
            parent[pu] = pv;
            rank[pv]++;
        }
    }
    public int removeStones(int[][] stones) {
        int n = stones.length;
        
        rank = new int[n];
        parent = new int[n];
        for(int i =0; i<n; i++){
            parent[i]  = i;
        }
        for(int i =0; i<n; i++){
            for(int j = i+1; j<n; j++){
                int row1 = stones[i][0];
                int col1 = stones[i][1];
                int row2 = stones[j][0];
                int col2 = stones[j][1];
                if(row1==row2 || col1==col2){
                    union(i, j);
                }
            }
        }
        int count = 0;
        for(int i =0; i<n; i++){
            if(parent[i]==i){
                count++;
            }
        }
        return n-count;
    }
}