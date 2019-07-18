package kyssion.leetcode.num300_350;

public class code306_累加数 {

    public static void main(String[] args) {
        long start = System.currentTimeMillis();
        System.out.println(new code306_累加数().isAdditiveNumber(
                "11235813213455890144"
        ));
        System.out.println(System.currentTimeMillis()-start);
    }

    /**
     * 超时
     *
     * @param num
     * @return
     */
    public boolean isAdditiveNumber(String num) {
        char[] numsArr = num.toCharArray();
        int start1 = 0;
        int start2;
        while (start1 < numsArr.length) {
            start2 = start1 + 1;
            while (start2 < numsArr.length) {
                int one = getInt(numsArr, 0, start1);
                int two = getInt(numsArr, start1 + 1, start2);
                int index = findNum(numsArr, one + two, start2 + 1);
                if (index != -1) {
                    if (isOk(numsArr, two, one + two, index + 1)) {
                        return true;
                    }
                }
                if (numsArr[start1 + 1] == '0') {
                    break;
                }
                start2++;
            }
            if (numsArr[0] == '0') {
                break;
            }
            start1++;
        }
        return false;
    }

    private boolean isOk(char[] numArr, int before, int next, int start) {
        if (start >= numArr.length) {
            return true;
        }
        int index = findNum(numArr, before + next, start);
        if (index != -1) {
            return isOk(numArr, next, before + next, index + 1);
        }
        return false;
    }

    private int getInt(char[] numArr, int start, int end) {
        if (start > end || start < 0 || end >= numArr.length) {
            return 0;
        }
        int item = 0;
        while (start <= end) {
            item = item * 10 + numArr[start] - '0';
            start++;
        }
        return item;
    }

    private int findNum(char[] numArr, int key, int start) {
        if (start < numArr.length && numArr[start] == '0') {
            if (key == 0) {
                return start;
            } else {
                return -1;
            }
        }
        int item = 0;
        while (start < numArr.length) {
            item = item * 10 + numArr[start] - '0';
            if (item == key) {
                return start;
            }
            start++;
        }
        return -1;
    }
}
