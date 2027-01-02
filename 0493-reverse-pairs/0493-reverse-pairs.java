class Solution {
    public int reversePairs(int[] nums) {
        int n = nums.length;
        return (int)merge(nums, 0, n-1);
    }
    public long merge(int nums[], int start, int last){
        if(start>=last){
            return 0;
        }
        int mid = start + (last-start)/2;
        long count = 0;
        count+=merge(nums, start, mid);
        count+=merge(nums, mid+1, last);
        int j = mid+1;
        for(int i =start; i<=mid; i++){
            while(j<=last && (long)nums[i]>2L*nums[j]){
                j++;
            }
            count+=j-(mid+1);
        }
        mergesort(nums, start, mid, last);
        return count;
    }
    public void mergesort(int nums[], int start, int mid, int last){
        int n = mid-start+1;
        int m = last-mid;
        int a1[] = new int[n];
        int a2[] = new int[m];
        for(int i =0; i<n; i++){
            a1[i] = nums[i+start];
        }
        for(int i =0; i<m; i++){
            a2[i] = nums[i+mid+1];
        }
        int p =0;
        int q =0;
        int k = start;
        while(p<n && q<m){
            if(a1[p]<=a2[q]){
                nums[k] = a1[p];
                p++;
            }
            else{
                nums[k] = a2[q];
                q++;
            }
            k++;
        }
        while(p<n){
            nums[k] = a1[p];
            p++;
            k++;
        }
        while(q<m){
            nums[k] = a2[q];
            q++;
            k++;
        }
    }
}