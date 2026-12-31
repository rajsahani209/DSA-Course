class Solution {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        int r = 0;
        long sum = 0;
        int l = 0;
        int max = 0;
        int n = nums.length;
        while(r<n){
            sum+=nums[r];
            while((long)nums[r]*(r-l+1)-sum>k){
                sum-=nums[l];
                l++;
            }
            max = Math.max(max, r-l+1);
            r++;
        }
        return max;
    }
}