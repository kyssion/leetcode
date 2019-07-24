package kyssion.leetcode.num300_350;

public class code338_比特位计数 {
    public static void main(String[] args) {
        int[] x = new code338_比特位计数().countBits(5);
    }
    public int[] countBits(int num) {
        int iteration = 0;
        int mark = 0;
        int[] speed = new int[num + 1];
        for (int index = 1; index <= num; index++) {
            speed[index] = 1 + speed[iteration];
            if (iteration == mark) {
                iteration = -1;
                mark = index;
            }
            iteration++;
        }
        return speed;
    }

    /**
     * 第二种迭代方法
     * @param num
     * @return
     */
    public int[] countBits2(int num) {
        int[] bitCount = new int[num + 1];
        for (int i = 1; i <= num; i++) {
            if ((i & 1) == 1) { // 奇数
                bitCount[i] = bitCount[i - 1] + 1;
            } else { // 偶数
                bitCount[i] = bitCount[i >> 1];
            }
        }
        return bitCount;
    }
}
