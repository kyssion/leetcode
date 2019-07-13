package kyssion.leetcode.num251_300;

public class code274_H指数 {

    public static void main(String[] args) {
        System.out.println(new code274_H指数().hIndex(
                new int[]{
                        3,0,6,1,5,4,3,2,3,4,5,4,3,2,1,1,2,2,3,4,5
                }
        ));
    }

    /**
     * 数组hash表
     * @param citations
     * @return
     */
    public int hIndex(int[] citations) {
        int[] speed = new int[citations.length + 1];
        for (int a = 0; a < citations.length; a++) {
            if (citations[a] >= citations.length) {
                speed[citations.length]++;
            } else {
                speed[citations[a]]++;
            }
        }
        int all = 0;
        for (int a = speed.length - 1; a >= 1; a--) {
            all += speed[a];
            if (a <= all) {
                return a;
            }
        }
        return 0;
    }
}
