package LCP;

public class LCR_寻找目标值二维数组 {
    public boolean findTargetIn2DPlants(int[][] plants, int target) {
        if(plants.length==0||plants[0].length==0){
            return false;
        }
        for(int i = 0,j = plants[0].length-1;i<plants.length;i++){
            while(j>=0&&plants[i][j]>target){
                j--;
            }
            if(plants[i][j]==target){
                return true;
            }
        }
        return false;
    }
}
