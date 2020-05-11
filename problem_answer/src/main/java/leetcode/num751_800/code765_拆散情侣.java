package leetcode.num751_800;

import java.util.IllegalFormatCodePointException;

public class code765_拆散情侣 {


    public static void main(String[] args) {
        System.out.println(new code765_拆散情侣().minSwapsCouples(
                new int[]{
                      4,9,0,3,1,8,5,7,2,6
                }
        ));
    }
    /**
     * 这个其实是一种树型结合的思考方法 ->
     * k 组相互不满足的数据最少需要k-1步才能复原
     * 那么问题就变成了 可以将原来的数据划分成多少个组
     * all = 组1长度-1+组2长度-1+。。。+组n长度-1;
     * @param row
     * @return
     */
    public int minSwapsCouples(int[] row){
        //表示情侣的作为编号
        boolean[] findIndex=new boolean[row.length/2];
        int speed = 0;//表示多少步
        int m=row.length/2;//表示还有多少座位没有分配
        int[] wNow = new int[row.length];
        for(int a=0;a<row.length;a++){
            wNow[row[a]] = a;
        }
        while(m>0){
            //找到第一个还没有分配的位置
            int startIndex=0;
            while(findIndex[startIndex]){
                startIndex++;
            }
            int startUser = row[startIndex*2];
            while(!findIndex[startIndex]){
                //当前用户的伴侣
                int pUser=(startUser&1)==0?startUser+1:startUser-1;
                //找到当前用户对应的伴侣的位置
                int pIndex = wNow[pUser];
                //当前伴侣的对位置
                int dpIndex =pIndex>>1;
                findIndex[startIndex] = true;
                m--;
                if(dpIndex!=startIndex){
                    if(findIndex[dpIndex]){
                        break;
                    }
                    startIndex = dpIndex;
                    startUser = (pIndex&1)==0?row[pIndex+1]:row[pIndex-1];
                    speed++;
                }else{
                    break;
                }
            }
        }
        return  speed;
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
        int k = 0;
        boolean[] deleteOne = new boolean[row.length/2];
        for (int a = 0; a < row.length; a += 2) {
            if(Math.abs(row[a]-row[a+1])==1){
                k++;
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
        return row.length/2-(rowNum==0?1:rowNum);
    }

    public int getNeedOneIndex(int needRightIndex,int[] row,int[] map){
        int rightNow = row[needRightIndex];//当前2号被谁占据
        int rightLeftNow = (rightNow&1)==0?rightNow+1:rightNow-1;//被用的2号情侣的伴侣的值
        int rightLeftNowIndex = map[rightLeftNow];//被占用的2号情侣伴侣的位置
        return (rightLeftNowIndex&1)==0?rightLeftNowIndex+1:rightLeftNowIndex-1;
    }

}
