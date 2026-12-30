class Solution {
    public int tribonacci(int n) {
        if(n==0) return 0;
        if(n==1) return 1;
        if(n==2) return 1;
        int t=0,t1=1,t2=1,c;
        for(c=3;c<=n;c++){
            int temp=t+t1+t2;
            t=t1;
            t1=t2;
            t2=temp;
        }
        return t2;
    }
}