package leetcode.num401_450;

import leetcode.util.ShowUtil;

import java.util.ArrayList;
import java.util.List;

public class code417_太平洋大西洋水流问题 {
    public static void main(String[] args) {
        var ans = new code417_太平洋大西洋水流问题().pacificAtlantic(new int[][]{{1,2,3},{8,9,4},{7,6,5}});
        System.out.println(ans);
    }
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> ans = new ArrayList<>();
        int[][] info = new int[heights.length][heights[0].length];
        for (int i = 0; i < heights.length; i++) {
            for (int j = 0; j < heights[0].length; j++) {
                if(i==0||j==0){
                    info[i][j]=0b01;
                }else{
                    if(info[i][j-1]==0b01&&heights[i][j]>=heights[i][j-1] || info[i-1][j]==0b01&&heights[i][j]>=heights[i-1][j]){
                        info[i][j]=0b01;
                    }
                }
            }
        }
        for(int i = heights.length-1; i >=0; i--) {
            for (int j = heights[0].length-1; j >=0; j--) {
                if(i==heights.length-1||j==heights[0].length-1){
                    info[i][j]= info[i][j] | 0b10;
                }else{
                    if((info[i][j+1]>>1)==1&&heights[i][j]>=heights[i][j+1] || (info[i+1][j]>>1)==1&&heights[i][j]>=heights[i+1][j]){
                        info[i][j]=0b10 |info[i][j];
                    }
                }
            }
        }
        for (int i = 0; i < heights.length; i++) {
            for (int j = 0; j < heights[0].length; j++) {
                if(info[i][j]==0b11){
                    List<Integer> list = new ArrayList<>();
                    list.add(i);
                    list.add(j);
                    ans.add(list);
                }
            }
        }
        return ans;
    }
}
