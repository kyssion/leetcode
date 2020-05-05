package leetcode.num751_800;

public class code765_拆散情侣 {


    public static void main(String[] args) {
        System.out.println(new code765_拆散情侣().minSwapsCouples(
                new int[]{
                        4,9,0,3,1,8,5,7,2,6
                }
        ));
    }

    /**
     * 思路有点问题 ， 其实很接近问题的答案了 ， 这种组合 ACDB很神奇一步就解决了 ， 其实这个只是一个小前提
     * @param row
     * @return
     */
    public int minSwapsCouples_error(int[] row) {
        int[] map = new int[row.length];
        for (int a = 0; a < row.length; a++) {
            map[row[a]] = a;
        }
        int rowNum = 0;
        boolean[] deleteOne = new boolean[row.length/2];
        for (int a = 0; a < row.length; a += 2) {
            if(Math.abs(row[a]-row[a+1])==1){
                rowNum++;
                continue;
            }
            int rightNowIndex = getNeedOneIndex(a+1,row,map);
            int rightNow = (row[a]&1)==0?row[a]+1:row[a]-1;
            int rightIndex =map[rightNow];//情侣2号位置
            if(rightIndex==rightNowIndex){
                int speedOne = (row[a]&1) == 0?row[a]:row[a]-1;
                int speedTwo = (row[rightIndex]&1)==0?row[rightIndex]:row[rightIndex]-1;
                if(!deleteOne[speedOne>>1]&&!deleteOne[speedTwo>>1]){
                    rowNum++;
                    deleteOne[speedOne>>1]=deleteOne[speedTwo>>1]=true;
                }
            }

        }
        return row.length/2-rowNum;
    }

    public int getNeedOneIndex(int needRightIndex,int[] row,int[] map){
        int rightNow = row[needRightIndex];//当前2号被谁占据
        int rightLeftNow = (rightNow&1)==0?rightNow+1:rightNow-1;//被用的2号情侣的伴侣的值
        int rightLeftNowIndex = map[rightLeftNow];//被占用的2号情侣伴侣的位置
        return (rightLeftNowIndex&1)==0?rightLeftNowIndex+1:rightLeftNowIndex-1;
    }

    /**
     * 和跳跃链路有关系 ， 有一些图论的东西 ， 到时候证明一下
     * @param row
     * @return
     */
    public int minSwapsCouples(int[] row) {
        boolean[] isFind = new boolean[row.length];
        int[] map = new int[row.length];
        for (int a = 0; a < row.length; a++) {
            map[row[a]] = a;
        }
        int ans = 0;
        for (int a=0;a<row.length;a+=2){
            if(isFind[row[a]]){
                continue;
            }
            isFind[a]=isFind[a+1] = true;
            do{

            }while(true);
        }
        return ans;
    }
}
