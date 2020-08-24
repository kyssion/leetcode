package leetcode.num651_700;

public class code679_24点游戏 {

    public static void main(String[] args) {
        System.out.println(new code679_24点游戏().judgePoint24(new int[]{
                1,2,1,2
        }));
    }

    class Num {
        int top;
        int down;
    }

    public boolean judgePoint24(int[] nums) {
        Num[] items = new Num[nums.length];
        for (int a = 0; a < nums.length; a++) {
            Num num = new Num();
            num.top = nums[a];
            num.down = 1;
            items[a] = num;
        }
        return judgePoint24(items);
    }

    private boolean judgePoint24(Num[] items) {
        if (items.length == 1) {
            int top = items[0].top;
            int down = items[0].down;
            if (down==0||top % down != 0) {
                return false;
            }
            return top / down == 24;
        }

        Num[] next = new Num[items.length - 1];
        for (int a = 0; a < items.length; a++) {
            for (int b = 0; b < items.length; b++) {
                if(a==b){
                    continue;
                }
                int start = 0;
                for(int c=0;c< items.length;c++){
                    if(c!=a&&c!=b){
                        next[start++] = items[c];
                    }
                }
                Num nowNext = jia(items[a],items[b]);
                next[next.length-1] = nowNext;
                if(judgePoint24(next)){
                    return true;
                }
                nowNext = jian(items[a],items[b]);
                next[next.length-1] = nowNext;
                if(judgePoint24(next)){
                    return true;
                }
                nowNext = cheng(items[a],items[b]);
                next[next.length-1] = nowNext;
                if(judgePoint24(next)){
                    return true;
                }
                nowNext = chu(items[a],items[b]);
                next[next.length-1] = nowNext;
                if(judgePoint24(next)){
                    return true;
                }
            }
        }
        return false;
    }

    private Num chu(Num one, Num two) {
        Num ans= new Num();
        ans.top = one.top* two.down;
        ans.down = one.down* two.top;
        return ans;
    }

    private Num cheng(Num one, Num two) {
        Num ans= new Num();
        ans.top = one.top* two.top;
        ans.down = one.down* two.down;
        return ans;
    }

    private Num jian(Num one, Num two) {
        int downItem = one.down*two.down;
        int topOne = one.top* two.down;
        int topTwo = two.top* one.down;
        Num ans= new Num();
        ans.top = topOne+topTwo;
        ans.down = downItem;
        return ans;
    }

    private Num jia(Num one, Num two) {
        int downItem = one.down*two.down;
        int topOne = one.top* two.down;
        int topTwo = two.top* one.down;
        Num ans= new Num();
        ans.top = topOne-topTwo;
        ans.down = downItem;
        return ans;
    }
}
