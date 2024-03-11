package leetcode.num2700_3000;

class CacheLineEffect {
    //考虑一般缓存行大小是64字节，一个 long 类型占8字节
    static  long[][] arr;

    public static void main(String[] args) {
        arr = new long[1024 * 1024][];
        for (int i = 0; i < 1024 * 1024; i++) {
            arr[i] = new long[8];
            for (int j = 0; j < 8; j++) {
                arr[i][j] = 0L;
            }
        }
        long sum = 0L;
        long marked = System.currentTimeMillis();
        for (int i = 0; i < 8; i+=1) {
            for(int j =0; j< 1024 * 1024;j++){
                sum = arr[j][i];
            }
        }
        System.out.println("Loop times:" + (System.currentTimeMillis() - marked) + "ms");

        marked = System.currentTimeMillis();
        for (int i = 0; i < 1024 * 1024; i+=1) {
            for(int j =0; j< 8;j++){
                sum = arr[i][j];
            }
        }
        System.out.println("Loop times:" + (System.currentTimeMillis() - marked) + "ms");
    }
}

public class code2907_价格递增的最大利润三元组 {

    public static void main(String[] args) {
        //
        System.out.println(new code2907_价格递增的最大利润三元组().maxProfit(
                new int[]{5,2,10,5,9},new int[]{50,6,25,1,35}
        ));
    }

    // todo code 2907. 价格递增的最大利润三元组 I
    public int maxProfit(int[] prices, int[] profits) {
        int speed = 1;
        int[] nowProfites = new int[profits.length];
        while(speed<=2){
            for (int a=profits.length-1;a>=0;a--){
                if (nowProfites[a]==-1){
                    continue;
                }
                boolean has = false;
                for (int b=speed;b<a;b++){
                    if (prices[a]>prices[b] && nowProfites[b]!=-1){
                        has = true;
                        nowProfites[a] = Math.max(nowProfites[a],nowProfites[b]==0?profits[a]+profits[b]:nowProfites[b]+profits[a]);
//                        nowProfites[a] = nowProfites[b]==0?profits[a]+profits[b]:nowProfites[b]+profits[a];

                    }
                }
                if (!has){
                    nowProfites[a] = -1;
                }
            }
            speed++;
        }
        int max = -1;
        for (int a=nowProfites.length-1;a>=0;a--){
            max = Math.max(nowProfites[a],max);
        }
        return max;
    }
}
