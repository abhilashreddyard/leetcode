class Solution {
    public String categorizeBox(int length, int width, int height, int mass) {
        int b=0,h=0;
        long v=(long)length*width*height;
        String s=new String();
        if((length>=10000||width>=10000||height>=10000)||v>=Math.pow(10,9)){
            b=1;
        }
        if(mass>=100){
            h=1;
        }
        if(b==1&&h==1){s="Both";}
        if(b==1&&h==0){ s= "Bulky";}
        if(b==0&&h==1){s= "Heavy";}
        if(b==0&&h==0){s= "Neither";}
        return s;
    }
}