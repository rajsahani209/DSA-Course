class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int s = -1;
        for(int i = n-2; i>=0; i--){
            if(nums[i+1]>nums[i]){
                s = i;
                break;
            }
        }
        if(s==-1){
            int start = 0;
            int last = n-1;
            while(start<last){
                int temp = nums[start];
                nums[start] = nums[last];
                nums[last] = temp;
                start++;
                last--;
            }
            return;
        }
        int swap = -1;
        for(int i =n-1; i>=0; i--){
            if(nums[i]>nums[s]){
                swap = i;
                break;
            }
        }
        int temp = nums[s];
        nums[s] = nums[swap];
        nums[swap] = temp;
        int j = s+1;
        int k = n-1;
        while(j<k){
            int tem = nums[j];
            nums[j] = nums[k];
            nums[k] = tem;
            j++;
            k--;
        }
    }
}