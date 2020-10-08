package leetcode.num451_500;

public class code457_环装数组循环 {

    public static void main(String[] args) {
//        System.out.println(new code457_环装数组循环().circularArrayLoop(
//                new int[]{
//                        2, -1, 1, 2, 2
//                }
//        ));
//        System.out.println(new code457_环装数组循环().circularArrayLoop(
//                new int[]{
//                        -2, 1, -1, -2, -2
//                }
//        ));
//        System.out.println(new code457_环装数组循环().circularArrayLoop(
//                new int[]{
//                        -1, 2
//                }
//        ));
        System.out.println(new code457_环装数组循环().circularArrayLoop(
                new int[]{
                        -1,-2,-3,-4,-5
                }
        ));
    }

    public boolean circularArrayLoop(int[] nums) {
        int length = nums.length;
        if (length == 0 || length == 1) {
            return false;
        }
        for (int a = 0; a < nums.length; a++) {
            if (nums[a] == 0) {
                continue;
            }
            int before = nums[a];
            int index = a;
            int beforeIndex = -1;
            while (true) {
                nums[index] = 0;
                if (before == 0) {
                    if(beforeIndex!=index) {
                        return true;
                    }else{
                        break;
                    }
                } else if (before < 0) {
                    int nextIndex = index + before >= 0 ? index + before : length - Math.abs(index + before) % length;
                    int newBefore = nums[nextIndex];
                    if (newBefore > 0) {
                        break;
                    }
                    before = newBefore;
                    beforeIndex = index;
                    index = nextIndex;
                } else {
                    int nextIndex = (index + before) % length;
                    int newBefore = nums[nextIndex];
                    if (newBefore < 0) {
                        break;
                    }
                    before = newBefore;
                    beforeIndex = index;
                    index = nextIndex;
                }
            }
        }
        return false;
    }

}
