class Solution {
    public void reverse(int nums[]){
        int start = 0;
        int n = nums.length;
        int last = n-1;
        while(start<last){
            int temp = nums[start];
            nums[start] = nums[last];
            nums[last] = temp;
            start++;
            last--;
        }
    }
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        for(int i =0; i<n; i++){
            for(int j =i; j<m; j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        for(int i =0; i<n; i++){
            reverse(matrix[i]);
        }
    }
}