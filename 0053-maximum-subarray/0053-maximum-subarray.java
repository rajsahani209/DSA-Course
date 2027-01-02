class Solution {
    public int maxSubArray(int[] nums) {
        int max = nums[0];
        int curr = nums[0];
        int n = nums.length;
        for(int i =1; i<n; i++){
            int sum = curr + nums[i];
            if(nums[i]>sum){
                curr = nums[i];
            }
            else{
                curr = sum;
            }
            if(curr>max){
                max = curr;
            }
        }
        return max;
    }
}