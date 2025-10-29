package data.code2025_10_30;

public class code1526_形成目标数组的子数组最少增加次数 {
    public int minNumberOperations(int[] target) {
        int ans = 0;
        int index = 0;
        int beforeNum = 0;
        while(index<target.length){
            int base = 0;
            while(index<target.length && target[index]>=beforeNum){
                beforeNum = target[index];
                index++;
            }
            ans+=beforeNum-base;
            while(index<target.length && target[index]<=beforeNum){
                beforeNum = target[index];
                index++;
            }
        }
        return ans;
    }
}
