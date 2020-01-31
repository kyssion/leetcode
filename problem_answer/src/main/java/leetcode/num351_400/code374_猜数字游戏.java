package leetcode.num351_400;

public class code374_猜数字游戏 {

    public static void main(String[] args) {
        System.out.println(new code374_猜数字游戏.Solution().guessNumber(2126753390));
    }

    public static class Solution extends GuessGame {
        public int guessNumber(int n) {
            long left = 1;
            long right = n;
            while (true) {
                int midle = (int) ((left + right) >> 1);
                int ans = guess(midle);
                if (ans == 0) {
                    return midle;
                } else if (ans == 1) {
                    left = midle + 1;
                } else {
                    right = midle - 1;
                }
            }
        }

        /**
         * 使用 关键就是中间值获取方法
         * @param n
         * @return
         */
        public int guessNumber2(int n) {
            int low = 1;
            int high = n;
            while (low <= high) {
                int mid = low + (high - low) / 2;
                int res = guess(mid);
                if (res == 0)
                    return mid;
                else if (res < 0)
                    high = mid - 1;
                else
                    low = mid + 1;
            }
            return -1;
        }
    }
    private static class GuessGame {
        int item = 1702766719;
        public int guess(int n) {
            return Integer.compare(item, n);
        }
    }
}
