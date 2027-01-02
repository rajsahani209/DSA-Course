class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> list = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);
        for(int i =0; i<n-3; i++){
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }
            for(int j = i+1; j<n-2; j++){
                if(j>i+1 && nums[j]==nums[j-1]){
                    continue;
                }
                int start = j+1;
                int last = n-1;
                while(start<last){
                    long sum = (long)nums[i] + nums[j] + nums[start] + nums[last];
                    if(sum>target){
                        last--;
                    }
                    else if(sum<target){
                        start++;
                    }
                    else{
                        list.add(new ArrayList<>(Arrays.asList(nums[i], nums[j], nums[start], nums[last])));
                        start++;
                        last--;
                        while(start<last && nums[start]==nums[start-1]){
                            start++;
                        }
                        while(start<last && nums[last]==nums[last+1]){
                            last--;
                        }
                    }
                }
            }
        }
        return list;
    }
}