class Solution {
    public int[] sortArray(int[] nums) {
        int n = nums.length;
        if(n==1){
            return nums; 
        }
        merge(nums, 0, n-1);
        return nums;
    }
    public void merge(int []nums, int start, int last){
        if(start>=last){
            return;
        }
        int mid = start + (last-start)/2;
        merge(nums, start, mid);
        merge(nums, mid+1, last);
        mergesort(nums, start, mid, last);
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
        int k = start;
        int i = 0;
        int j = 0;
        while(i<n && j<m){
            if(a1[i]>a2[j]){
                nums[k] = a2[j];
                j++;
            }
            else{
                nums[k] = a1[i];
                i++;
            }
            k++;
        }
        while(i<n){
            nums[k] = a1[i];
            k++;
            i++;
        }
        while(j<m){
            nums[k] = a2[j];
            k++;
            j++;
        }
    }
}