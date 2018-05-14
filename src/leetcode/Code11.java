package leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class Code11 {
    public static void main(String[] args) {
        System.out.println(new Code11().maxArea2(new int[]{
                2, 1,4,0,0,0,4
        }));
    }

    public int maxArea(int[] height) {
        Item[] items = new Item[height.length];
        for (int a = 0; a < height.length; a++) {
            Item item = new Item();
            item.value = height[a];
            item.index = a;
            items[a] = item;
        }
        Arrays.sort(items, new Comparator<Item>() {
            @Override
            public int compare(Item o1, Item o2) {
                return o1.value - o2.value;
            }
        });
        int[] needMax = new int[height.length];
        Arrays.fill(needMax, -1);
        int maxIndex = Integer.MIN_VALUE;
        int minIndex = Integer.MAX_VALUE;
        int maxM = Integer.MIN_VALUE;
        for (int a = items.length - 1; a >= 0; a--) {
            minIndex = Math.min(items[a].index, minIndex);
            maxIndex = Math.max(items[a].index, maxIndex);
            int way = Math.max(Math.abs(items[a].index - minIndex), Math.abs(items[a].index - maxIndex));
            maxM =Math.max(items[a].value * way,maxM);
        }
        return maxM;
    }

    class Item {
        int value;
        int index;
    }

    /**
     * 更换贪心策略进行优化
     * @param x
     * @return
     */
    public int maxArea2(int[] x){
        int left = 0;
        int right = x.length-1;
        int now=x[left];int max=Integer.MIN_VALUE;
        while(left<=right){
            while(left<=right){
                if (x[right]>=now){
                    max=Math.max((right-left)*now,max);
                    break;
                }
                max=Math.max((right-left)*x[right],max);
                right--;
            }
            while(left<=right){
                if (x[left]>now){
                    now=x[left];break;
                }
                left++;
            }
        }
        return max;
    }
}
