package leetcode.num801_850;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class code823_带因子的二叉树 {


    public static void main(String[] args) {
        System.out.println(new code823_带因子的二叉树().numFactoredBinaryTrees(
                new int[]{
                        2,4,5,10
                }
        ));
    }

    private static final int I = 1000000007;
    public int numFactoredBinaryTrees(int[] arr) {
        Arrays.sort(arr);
        Map<Integer, Integer> itemIndexMap = new HashMap<>();
        for (int a=0;a<arr.length;a++){
            itemIndexMap.put(arr[a],a);
        }
        int[] ans = new int[arr.length];
        for (int a=0;a< arr.length;a++){
            ans[a] = 1;
        }
        for (int a=1;a<arr.length;a++){
            for(int b=0;b<a;b++){
                if(arr[a]%arr[b]==0){
                    int index = itemIndexMap.getOrDefault(arr[a]/arr[b], -1);
                    if (index!=-1){
                        ans[a]=ans[a]+ans[b]*ans[index]%I;
                    }
                }
            }
        }
        int l = 0;
        for (int a=0;a< arr.length;a++){
            l=(l+ans[a])%I;
        }
        return l;
    }
}
