class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums.length;
        for(int i =0; i<n; i++){
            int key = target-nums[i];
            if(map.containsKey(key)){
                return new int[]{i, map.get(key)};
            }
            else{
                map.put(nums[i], i);
            }
        }
        return new int[]{-1, -1};
    }
}