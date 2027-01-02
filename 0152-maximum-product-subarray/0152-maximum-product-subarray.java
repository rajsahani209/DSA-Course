class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int suff = 1;
        int pref = 1;
        int max = Integer.MIN_VALUE;
        for(int i =0; i<n; i++){
            suff*=nums[i];
            pref*=nums[n-1-i];
            max = Math.max(max, Math.max(suff, pref));
            if(suff==0){
                suff = 1;
            }
            if(pref ==0){
                pref= 1;
            }
        }
        return max;
    }
}