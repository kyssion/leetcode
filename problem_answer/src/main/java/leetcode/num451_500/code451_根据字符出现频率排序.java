package leetcode.num451_500;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;

public class code451_根据字符出现频率排序 {

    public static void main(String[] args) {
        System.out.println(new code451_根据字符出现频率排序().frequencySort(
                "Aabb"
        ));
    }

    public String frequencySort(String s) {
        int[][] map = new int[256][2];
        char[] item = s.toCharArray();
        for (int a=0;a<item.length;a++){
            map[item[a]][0]++;
            map[item[a]][1] = item[a];
        }
        Arrays.sort(map, (one,two)-> two[0]-one[0]);
        StringBuilder stringBuilder = new StringBuilder();
        for (int a=0;a<map.length;a++){
                while(map[a][0]!=0) {
                    stringBuilder.append((char) map[a][1]);
                    map[a][0]--;
                }
        }
        return stringBuilder.toString();
    }


    /**
     * 新的思路
     * @param s
     * @return
     */
    public String frequencySort2(String s) {
        int[] hash=new int[256];
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            hash[s.charAt(i)]++;
        }
        int[] hash1=hash.clone();//这个数组是为了找到hash数组排序后对应的下标
        Arrays.sort(hash);//将数组排序
        for(int i = 255; i >= 0 && hash[i] > 0;i--){//为0的部分直接不用管
            for(int j = 0;j < 256;j++){   //从未排序的里面找到对应值
                if(hash[i] == hash1[j]){
                    while(hash1[j]-->0)
                        sb.append((char)j);
                }
            }
        }
        return sb.toString();
    }
}
