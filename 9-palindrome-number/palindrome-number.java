class Solution {
    public boolean isPalindrome(int x) {
        if(x<0) return false;
        int rev=0,m,r;
        m= x;
        while(m>0){
            r=m%10;
            rev=rev*10+r;
            m=m/10;
        }
        if (x==rev) return true;
        else return false;
    }
}