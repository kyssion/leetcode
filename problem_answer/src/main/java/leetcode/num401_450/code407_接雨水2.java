package leetcode.num401_450;

public class code407_接雨水2 {
    public int trapRainWater(int[][] heightMap) {
        int[][] maxLineRight = new int[heightMap.length][heightMap[0].length];
        int[][] maxCowRight = new int[heightMap.length][heightMap[0].length];
        for (int a = 0; a < heightMap.length; a++) {
            for (int b = 0; b < heightMap[a].length; b++) {
                maxLineRight[a][b] = b == 0 ? heightMap[a][b] : Math.max(maxLineRight[a][b - 1], heightMap[a][b]);
            }
        }

        for (int b = 0; b < heightMap[0].length; b++) {
            for (int a = 0; a < heightMap.length; a++) {
                maxCowRight[a][b] = a == 0 ? heightMap[a][b] : Math.max(maxCowRight[a - 1][b], heightMap[a][b]);
            }
        }

        int ans = 0;
        for (int a = heightMap.length-1; a >=0; a--) {
            for (int b = 0; b < heightMap[a].length; b++) {

            }
        }
        return 0;
    }
}
