package kyssion.leetcode.num401_450;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class code406_根据身高重建队列_P {

    public static void main(String[] args) {
        System.out.println(System.currentTimeMillis());
        System.out.println(Long.MAX_VALUE);
        System.out.println(Integer.MAX_VALUE);
        System.out.println(4294967296L);
        int[][] arr = new code406_根据身高重建队列_P().reconstructQueue(
                new int[][]{{7,0},{4,4},{7,1},{5,0},{6,1},{5,2}}
        );
    }
    /**
     * @param people
     * @return
     */
    public int[][] reconstructQueue(int[][] people) {
        Arrays.sort(people,new Comparator<int[]>(){
            public int compare(int[] o1,int[] o2){
                return o1[0]==o2[0]?o1[1]-o2[1]:o2[0]-o1[0];
            }
        });

        List<int[]> res = new ArrayList<>();

        for(int[] item:people) {
            res.add(item[1], item);
        }

        return res.toArray(new int[res.size()][]);
    }
}
