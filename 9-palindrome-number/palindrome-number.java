class Solution {
    public boolean isPalindrome(int x) {
        if(x<0) return false;
        long rev=0,m;
        m=(long) x;
        while(m>0){
            rev=rev*10+m%10;
            m/=10;
        }
        if ((long)x==rev) return true;
        else return false;
    }
}