package leetcode;

public class code2145_统计隐藏数组的数目 {
    public static void main(String[] args) {
        System.out.println(new code2145_统计隐藏数组的数目().numberOfArrays(
                //
                new int[]{4,-7,2},3,6
        ));
    }

    public int numberOfArrays(int[] differences, int lower, int upper) {
        long min = 0, max = 0,before=0;
        for (int difference : differences) {
            before = before + difference;
            min = Math.min(before, min);
            max = Math.max(before, max);
        }
        return (int)Math.max(0, upper-(max+(lower-min))+1);
    }
}



//  1 2 3 4 5 6
