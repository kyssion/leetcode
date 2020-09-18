package leetcode.num451_500;

public class code461_汉明距离 {
    public int hammingDistance(int x, int y) {
        int item = x^y;
        int start = 0;
        while(item!=0){
            if((item&1)==1){
                start++;
            }
            item = item>>1;
        }
        return start;
    }
}
