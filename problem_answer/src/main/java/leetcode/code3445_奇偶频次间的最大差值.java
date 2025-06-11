package leetcode;

public class code3445_奇偶频次间的最大差值 {
    public static void main(String[] args) {
        var item = new code3445_奇偶频次间的最大差值();
        System.out.println(item.maxDifference("",1));
        System.out.println(item.numMax);
        int i = 1228800000;
    }
    int numMax = 0;
    public int maxDifference(String s, int k) {
        long one = System.currentTimeMillis();
        int i=0;
        for(int a=0;a<3*10000*4*4*4*4*4*4;a++){
            i+=getNum(a);
        }
        long two = System.currentTimeMillis();
        System.out.println(two-one);
        return i;
    }
    int[][] num = new int[][]{
            {1,2,3,4,5,6,7,8,9,10},
            {1,2,3,4,5,6,7,8,9,10},
            {1,2,3,4,5,6,7,8,9,10},
            {1,2,3,4,5,6,7,8,9,10},
            {1,2,3,4,5,6,7,8,9,10},
            {1,2,3,4,5,6,7,8,9,10},
    };

    private int getNum(int a) {
        int j = 0;
        for(int i=0;i<10;i++){
            j+=num[a%5][i];
            numMax++;
        }
        return j;
    }
}
