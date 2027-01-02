class Solution {
    public List<Integer> getRow(int n) {
        List<Integer> temp = new ArrayList<>();
        long ans = 1;
        temp.add(1);
        for(int j =1; j<=n; j++){
            ans = ans*(n-j+1);
            ans = ans/j;
            temp.add((int)ans);
        }
        return temp;
    }
}