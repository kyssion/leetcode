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

    //把问题转化成路径问题
    public int minSwapsCouples2(int[] row) {
        // 构建一个map映射全新
        int[] map = new int[row.length];
        for(int a=0;a<row.length;a++) {
            map[row[a]] = a;
        }
        int times = 0;
        for(int a=0;a<row.length;a+=2){
            if(row[a]==-1){
                continue;
            }
            if(Math.abs(row[a]-row[a+1])==1&&Math.min(row[a],row[a+1])%2==0){
                row[a] = -1;
                row[a+1] = -1;
            }else{
                int startIndex = a;
                int startValue = row[a];
                while(startValue!=-1) {
                    int nextValue = row[startIndex]%2==0?row[startIndex]+1:row[startIndex]-1;
                    int nextIndex = map[nextValue];
                    row[startIndex] = -1;
                    row[nextIndex] = -1;
                    times++;
                    startIndex = nextIndex%2==0?nextIndex+1:nextIndex-1;
                    startValue = row[startIndex];
                }
                times--;
            }
        }
        return times;
    }
}
