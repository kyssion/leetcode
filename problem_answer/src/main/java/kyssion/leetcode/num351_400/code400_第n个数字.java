package kyssion.leetcode.num351_400;

public class code400_第n个数字 {
    public static void main(String[] args) {
//        System.out.print(new code400_第n个数字().findNthDigit(13));

        for (int a=1;a<=1000000000;a++){
            System.out.print(new code400_第n个数字().findNthDigit(a));
        }
        System.out.println();
//        System.out.print(new code400_第n个数字().findNthDigit(188));
        System.out.print(new code400_第n个数字().findNthDigit(189));
        System.out.print(new code400_第n个数字().findNthDigit(190));
        System.out.print(new code400_第n个数字().findNthDigit(191));
        System.out.print(new code400_第n个数字().findNthDigit(192));
//        System.out.print(new code400_第n个数字().findNthDigit(193));
    }

    public int findNthDigit(int n) {
        if(n<=9){
            return n;
        }
        int item = 1;
        int speed = 1;
        int before = 0;
        while(before+item*9*speed<=n){
            before += item*9*speed;
            item = item*10;
            speed++;
        }
        return ans(item,speed,n-before);
    }

    private int ans(int item,int speed, int i) {
        if(i<=speed){
             return i==0?9:getNum(item,speed,i);
        }else {
            int num = (i-1)/speed;
            int or =i%speed;
            item = item+num;
            return ans(item,speed,or==0?speed:or);
        }
    }

    private int getNum(int item, int speed, int i) {
        while((speed-i)>0){
            item = item/10;
            i++;
        }
        return item%10;
    }

    /**
     * 玄学...   ....   思想很简单就是正交取余,但是实现好麻烦.... 反思一下
     * @param n
     * @return
     */

    public int findNthDigit1(int n) {
        int maxi=0;
        int i=1;
        while(n>maxi+i*(Math.pow(10,i)-Math.pow(10,i-1))) {
            maxi+=i*(Math.pow(10,i)-Math.pow(10,i-1));
            i++;
        }
        n-=maxi;
        n--;
        int remain=n%i;
        int counter=n/i;
        int inwhich=(int) Math.pow(10,i-1)+counter;

        int rtn=0;

        for (int j = 0; j <i-remain ; j++) {
            rtn=inwhich%10;
            inwhich/=10;
        }
        return rtn;
    }
}
