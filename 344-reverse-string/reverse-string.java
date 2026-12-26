class Solution {
    public void reverseString(char[] s) {
        reverse(s,0);
    }
    public void reverse(char[] s,int idx) {
        if (idx >= s.length / 2) return;
        
        char temp = s[idx];
        s[idx] = s[s.length - idx - 1];
        s[s.length - idx - 1] = temp;
        
        reverse(s, idx + 1);
    }
}