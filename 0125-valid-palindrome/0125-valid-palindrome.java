class Solution {
    public boolean ans(String s){
        int i =0;
        int j =s.length()-1;
        while(i<j){
            if(s.charAt(i) != s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
    public boolean isPalindrome(String s) {
        String ans = "";
        int n = s.length();
        for(int i =0; i<n; i++){
            char ch = s.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                ans+=Character.toLowerCase(ch);
            }
        }
        return ans(ans);
    }
}