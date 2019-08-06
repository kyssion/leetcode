package kyssion.leetcode.num351_400;

public class code390_消除游戏 {
    public static void main(String[] args) {
        System.out.println(new code390_消除游戏().lastRemaining(10));
    }
    public int lastRemaining(int n) {
        if(n==1){
        return 1;
    }
    int start = 2;
    int end = n%2==0?n:n-1;
    int speed = 2;
    int tuss=2;
        int allNum = n/2;
        while(start<end){
            if(tuss%2==1){
                start+=speed;
                if(allNum%2!=0){
                    end = end-speed;
                }
            }else{
                end = end-speed;
                if(allNum%2!=0){
                    start+=speed;
                }
            }
            tuss++;
            speed*=2;
            allNum = allNum/2;
        }
        return start;
    }

    public int lastRemaining2(int n) {
        int l=1,r=n;
        int base=1;
        int g=0;
        boolean f=false;
        while(l<r){
            base*=2;
            f=!f;
            g=f?l:r%base;
            if(r%base==g) r-=base/2;
            if(l%base==g) l+=base/2;
        }
        return r;
    }
}
