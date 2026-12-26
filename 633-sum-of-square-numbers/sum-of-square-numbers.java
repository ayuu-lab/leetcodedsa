class Solution {
    public boolean judgeSquareSum(int c) {
        double r = (int)Math.sqrt(c);
        int i=0;
        while(i<=r){
            if((i*i)+(r*r)==c) return true;
            else if ((i*i)+(r*r)>c) r--;
            else i++;
        }
        return false;
    }
}