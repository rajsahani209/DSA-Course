class Solution {
    public void reverseString(char[] s) {
        int n = s.length;
        int start = 0;
        int last = n-1;
        while(start<last){
            char c = s[start];
            s[start] = s[last];
            s[last] = c;
            start++;
            last--;
        }
    }
}