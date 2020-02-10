package leetcode.num401_450;

public class code440_字典序第k小数字 {

    public static void main(String[] args) {
        System.out.println(new code440_字典序第k小数字().findKthNumber(10, 3));
    }

    //有问题, 找到的不是最小的
    public int findKthNumber(int n, int k) {
        int[] ins = new int[]{
                1,11,111,1111,11111,111111,1111111,11111111,111111111,1111111111
        };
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
        return item;
    }
}
