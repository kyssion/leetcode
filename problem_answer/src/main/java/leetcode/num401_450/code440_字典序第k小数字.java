package leetcode.num401_450;

public class code440_字典序第k小数字 {

    public static void main(String[] args) {
        for(int a=0;a<999;a++)
        System.out.println(new code440_字典序第k小数字().findKthNumber(999, a+1));
    }

    //有问题, 找到的不是最小的
    public int findKthNumber(int n, int k) {
        int[] ins = new int[]{
                1,11,111,1111,11111,111111,1111111,11111111,111111111,1111111111
        };
        int before = n;
        int length = 0;
        boolean isStart = true;
        while(n!=0){
            length++;
            n=n/10;
        }
        int item = 0;
       int start;
       int next;
        while (k!=0){
             start = k/ins[length-1];
             next = k%ins[length-1];
             length--;
            if(isStart){
                start = next==0?start:start+1;
                isStart=false;
            }else{
                start = next==0?start-1:start;
            }
            item = item*10+start;
            if(next==0){
                while (length!=0){
                    item=item*10+9;
                    length--;
                }
                break;
            }else{
                k = next-1;
            }
        }
        //todo 这里缺少回归逻辑
        /**
         * 比如:
         * 1
         * 10
         * 100
         * 1000
         * 10000
         * 100000
         * 100001
         * 100002
         * 100003
         * 100004
         * 100005
         * 100006
         * 100007
         * 100008
         * 100009
         * 10001
         * 100010
         *
         * 这个数组的 上线1000001 第10个
         * 其实减的时候每次减一个数量级...... 暂时不写了
         */
        if(item>before){
            int needNext = item%10;
        }
        return item;
    }
}
