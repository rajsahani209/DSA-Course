class Solution {
    public List<Integer> majorityElement(int[] nums) {

        int cand1 = 0;
        int cand2 = 0;
        int count1 = 0;
        int count2 = 0;

        int n = nums.length;

        for(int i = 0; i < n; i++){
if(count1 > 0 && cand1 == nums[i]){
    count1++;
}
else if(count2 > 0 && cand2 == nums[i]){
    count2++;
}
else if(count1 == 0){
    cand1 = nums[i];
    count1 = 1;
}
else if(count2 == 0){
    cand2 = nums[i];
    count2 = 1;
}
else{
    count1--;
    count2--;
}
        }

        count1 = 0;
        count2 = 0;

        List<Integer> list = new ArrayList<>();

        for(int i = 0; i < n; i++){
            if(nums[i] == cand1){
                count1++;
            }
            if(nums[i] == cand2){
                count2++;
            }
        }

        if(count1 > n/3){
            list.add(cand1);
        }

        if(count2 > n/3){
            list.add(cand2);
        }

        return list;
    }
}