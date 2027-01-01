class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        int cand = nums[0];
        int count = 1;
        for(int i =1; i<n; i++){
            if(count==0){
                cand = nums[i];
                count++;
            }
            else if(cand==nums[i]){
                count++;
            }
            else{
                count--;
            }
        }
        int k = 0;
        for(int i =0; i<n; i++){
            if(cand==nums[i]){
                k++;
            }
        }
       return cand;
    }
}