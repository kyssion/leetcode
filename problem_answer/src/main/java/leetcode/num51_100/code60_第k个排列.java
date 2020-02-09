package leetcode.num51_100;

//todo 关键字设计的很独特
public class code60_第k个排列 {
    public static void main(String[] args) {
        System.out.println(new code60_第k个排列().getPermutation2(9, 40320));
        System.out.println(new code60_第k个排列().getPermutation(9, 40320));
        System.out.println(new code60_第k个排列().getPermutation2(8, 123));
        System.out.println(new code60_第k个排列().getPermutation(8, 123));
        System.out.println(new code60_第k个排列().getPermutation2(2, 2));
        System.out.println(new code60_第k个排列().getPermutation2(3, 4));
    }

    int[] ins = new int[]{
            1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880
    };

    public String getPermutation(int n, int k) {
        char[] item = new char[n];
        boolean[] use = new boolean[10];
        int speed = 0;
        int length = n;
        while (k != 0) {
            int now = k / ins[--n];
            int next = k - now * ins[n];
            if (next != 0) {
                now += 1;
            }
            for (int a = 1, s = 0; a <= length; a++) {
                if (!use[a] && ++s == now) {
                    item[speed++] = (char) ('0' + a);
                    use[a] = true;
                    break;
                }
            }
            k = next;
        }
        while (speed < length) {
            for (int a = length; a >= 1; a--) {
                if (!use[a] && speed < length) {
                    item[speed++] = (char) ('0' + a);
                }
            }
        }
        return new String(item);
    }

    //todo 余数来进行处理 ， 注意特殊的位置 当前最大值 <= 之前的值
    public String getPermutation2(int n, int k) {
        int[] ins = new int[]{
                1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880
        };
        StringBuilder ans = new StringBuilder();
        int length = n;
        boolean[] use = new boolean[10];
        while (k != 0) {
            int now = k / ins[--n];
            int next = k - now * ins[n];
            if (next != 0) {
                now += 1;
            }
            for (int a = 0, speed = 0; a < length; a++) {
                if (!use[a]) {
                    speed++;
                }
                if (speed == now) {
                    ans.append(a + 1);
                    use[a] = true;
                    break;
                }
            }
            k = next;
        }
        while (length > 0) {
            if (!use[length - 1]) {
                ans.append(length);
            }
            length--;
        }
        return ans.toString();
    }
}
