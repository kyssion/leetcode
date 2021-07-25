package leetcode.num1700_1750;

import java.util.HashMap;
import java.util.Map;

public class code1743_从相邻元素对还原数组 {
    public int[] restoreArray(int[][] adjacentPairs) {
        if(adjacentPairs.length==0){
            return new int[]{};
        }
        boolean[] use = new boolean[adjacentPairs.length];
        use[0] = true;
        int[] findRight = getArr(adjacentPairs[0][1],use);
        int[] findLeft = getArr(adjacentPairs[0][0],use);
        int[] ans = new int[adjacentPairs.length+1];
        int index = 0;
        int i = 0;
        while(index<findLeft.length&&i<findLeft.length){
            ans[index++] = findLeft[i++];
        }
        i= 0;
        while(index<findLeft.length&&i<findRight.length){
            ans[index++] = findRight[i];
        }
        return ans;
    }

    private int[] getArr(int i, boolean[] use) {

    }
}
