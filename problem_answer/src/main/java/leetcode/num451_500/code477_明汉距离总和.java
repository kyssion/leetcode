package leetcode.num451_500;

public class code477_明汉距离总和 {

    public static void main(String[] args) {
//        System.out.println(new code477_明汉距离总和().totalHammingDistance(
//                new int[]{
//                        4,14,2,15,14
//                }
//        ));
        System.out.println(new code477_明汉距离总和().totalHammingDistance(
                new int[]{
                        4,14,4
                }
        ));
    }

    //4表示为0100，14表示为1110，2表示为0010
    //0100
    //1110
    //0010
    //1111
    //1110
    //4+4+4+6

    //4 14 4
    //0100
    //1110
    //0100

    public int totalHammingDistance(int[] nums) {
        int[][] arr = new int[32][2];
        for (int num : nums) {
            append(arr, num);
        }
        int all = 0;
        for (int[] ints : arr) {
            all += ints[0] * ints[1];
        }
        return all;
    }

    private void append(int[][] arr, int num) {
        int start=0;
        while(num!=0){
            int item = (num&1);
            arr[start][item]++;
            start++;
            num = num>>1;
        }
        while(start<32){
            arr[start][0]++;
            start++;
        }
    }
}
