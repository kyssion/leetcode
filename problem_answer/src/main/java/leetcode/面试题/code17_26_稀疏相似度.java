package leetcode.面试题;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class code17_26_稀疏相似度 {
    public static void main(String[] args) {
        System.out.println(new code17_26_稀疏相似度().computeSimilarities(
                new int[][]{
                        {14, 15, 100, 9, 3},
                        {32, 1, 9, 3, 5},
                        {15, 29, 2, 6, 8, 7},
                        {7, 10}
                }
        ));
    }
    class Item {
        int index;
        int value;
        public Item(int index, int value){
            this.index = index;
            this.value = value;
        }
    }
    public List<String> computeSimilarities(int[][] docs) {
        List<Item> items = new ArrayList<>();
        for (int a=0;a<docs.length;a++){
            for (int b = 0; b< docs[a].length;b++){
                items.add(new Item(a, docs[a][b]));
            }
        }
        items.sort(new Comparator<Item>() {
            @Override
            public int compare(Item o1, Item o2) {
                return o1.value==o2.value?o1.index-o2.index : o1.value-o2.value;
            }
        });
        int [][] ansMap = new int[docs.length][docs.length];
        int start = 0;
        int end = 0;
        while(end < items.size()){
            while(end < items.size() && items.get(end).value == items.get(start).value){
                end ++;
            }
            while(start< end){
                for (int a=start+1;a< end;a++){
                    if (items.get(start).index!=items.get(a).index){
                        ansMap[items.get(start).index][items.get(a).index]++;
                    }
                }
                start++;
            }
        }
        List<String> ans = new ArrayList<>();
        for (int a=0;a<ansMap.length;a++){
            for (int b=0 ;b< ansMap.length;b++){
                if (ansMap[a][b]==0){
                    continue;
                }
                double value = (double)(ansMap[a][b])/(double)(docs[a].length+docs[b].length-ansMap[a][b]);
                ans.add(String.format("%d,%d: %.4f",a,b,value));
            }
        }
        return ans;
    }
}
