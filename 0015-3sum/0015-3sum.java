class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);
        for(int i =0; i<n; i++){
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }
            int start = i+1;
            int last = n-1;
            while(start<last){
                
                int sum = nums[i] + nums[start] + nums[last];
                if(sum>0){
                    last--;
                }
                else if(sum<0){
                    start++;
                }
                else{
                    ans.add(new ArrayList<>(Arrays.asList(nums[i], nums[start], nums[last])));
                    start++;
                    last--;
                    while(start<last && nums[start]==nums[start-1]){
                    start++;
                }
                    while(last>start && nums[last]==nums[last+1]){
                    last--;
                    }
                }
                
            }
        }
        return ans;
    }
}