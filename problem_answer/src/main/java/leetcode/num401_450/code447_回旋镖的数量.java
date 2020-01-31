package leetcode.num401_450;

import java.util.HashMap;

public class code447_回旋镖的数量 {
    /**
     * 这一道题目其实没有什么特别好用的方法， map+双重for循环
     * @param points
     * @return
     */
    public int numberOfBoomerangs(int[][] points) {
        HashMap<Integer,Integer> hashMap = new HashMap<>();
        int count = 0;
        for(int i = 0;i < points.length;i++){
            hashMap.clear();
            for(int j = 0;j < points.length;j++){
                if(i == j){
                    continue;
                }
                int distance = (points[i][0] - points[j][0])*(points[i][0] - points[j][0]) + (points[i][1] - points[j][1])*(points[i][1] - points[j][1]);
                count += hashMap.getOrDefault(distance,0)*2;
                hashMap.put(distance,hashMap.getOrDefault(distance,0) + 1);
            }
        }
        return count;
    }
}
