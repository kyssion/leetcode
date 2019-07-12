package kyssion.leetcode.num251_300;

public class code264_丑数2 {
    public static void main(String[] args) {
        code264_丑数2 code264_丑数2 = new code264_丑数2();
            System.out.println(code264_丑数2.nthUglyNumber(1352));
            System.out.println(code264_丑数2.nthUglyNumber2(1352));
    }

    /**
     * 速度太慢
     *
     * @param n
     * @return
     */
    public int nthUglyNumber(int n) {
        int[] arr = new int[1691];
        int[] i = new int[]{
                2, 3, 5
        };
        arr[1] = 1;
        for (int a = 1; a < n; a++) {
            int min = Integer.MAX_VALUE;
            for (int b = 0; b < 3; b++) {
                for (int c = a; c >= 1 && arr[c] * i[b] > arr[a]; c--) {
                    min = Math.min(arr[c] * i[b], min);
                }
            }
            arr[a + 1] = min;
        }
        return  arr[n];
    }

    /**
     * 速度优化
     *
     * @param n
     * @return
     */
    public int nthUglyNumber2(int n) {
        int[] arr = new int[1691];
        int[][] i = new int[][]{
                {2, 3, 5},
                {1, 1, 1}
        };
        arr[1] = 1;
        for (int a = 1; a < n; a++) {
            int min = Integer.MAX_VALUE;
            int index = 0;
            for (int b = 0; b < 3; b++) {
                if (i[0][b] * arr[i[1][b]] <= arr[a]) {
                    i[1][b]++;
                    b--;
                } else {
                    if (i[0][b] * arr[i[1][b]] < min) {
                        index = b;
                        min = i[0][b] * arr[i[1][b]];
                    }
                }
            }
            i[1][index]++;
            arr[a + 1] = min;
        }
        return arr[n];
    }

    /**
     * 这个是我上面写法的优化
     * @param n
     * @return
     */
    public int nthUglyNumber3(int n) {
        int u2 = 0;
        int u3 = 0;
        int u5 = 0;

        int num = 0;

        int[] helper = new int[n];
        helper[0] = 1;
        for(int i = 1; i < n; i++){
            num = min(helper[u2] * 2, helper[u3] * 3, helper[u5] * 5  );
            helper[i] = num;
            if(num == helper[u2] * 2)
                u2++;
            if(num == helper[u3] * 3)
                u3++;
            if(num == helper[u5] * 5)
                u5++;
        }
        return helper[n - 1];
    }

    private int min(int i, int j , int k){
        int temp = i < j ? i : j;
        return temp < k ? temp : k;
    }
}
