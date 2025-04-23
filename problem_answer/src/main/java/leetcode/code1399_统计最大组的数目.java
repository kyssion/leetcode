package leetcode;

import java.util.Arrays;

public class code1399_统计最大组的数目 {
    public static void main(String[] args) {
        System.out.println(new code1399_统计最大组的数目().countLargestGroup(13));
    }
    public int countLargestGroup(int n) {
        int[] map = new int[40];
        for (int a=1;a<=n;a++){
            map[getNum(a)]++;
        }
        Arrays.sort(map);
        int ans = 1;
        for (int a=1, canAns = 1;a<map.length;a++){
            if(map[a]==map[a-1]){
                canAns++;
            }else{
                canAns = 1;
            }
            ans = Math.max(canAns,ans);
        }
        return ans;
    }
    public int getNum(int item){
        int ans =0;
        while(item !=0 ){
            ans += item%10;
            item = item / 10;
        }
        return ans;
    }
}
