package kyssion.leetcode.num300_350;

import javax.swing.border.EmptyBorder;
import java.util.Arrays;

public class code324_摆动排序2 {

    /**
     * 这题有一个三项切分的思路可以学习一下
     * <p>
     * [c++] 三向切分
     * <p>
     * 寻找第 k 大的元素，这里选择第 n/2 大元素，即寻找中位数，假设它的值是 mid，可以使用 O(n) 搞定它。因为 cpp 库已经提供了 nth_element 这个函数了，就不重复造轮子了，感兴趣的同学，参考 215 题：https://leetcode-cn.com/problems/kth-largest-element-in-an-array/comments/64977
     * 三向切分，整个数组被切分成 [------,======,+++++]，即荷兰国旗问题，参考 75 题：https://leetcode-cn.com/problems/sort-colors/comments/64938 。三向切分注意，我们需要把比 mid 大的数安排到 mid 左边，比 mid 小的数安排到 mid 右边，最后数组大概像是这样 [++++++,=====,-------].
     * 当你掌握了上面两个基础技术后（强烈建议去做一下 75、215)。
     * <p>
     * 怎么把一个三向切分好的数组变成摆数组，可以使用“索引”映射这个方法（有人称为索引改写，有人称为虚拟索引，怎么说都行，我也是从大神那里学习过来的），假设数组大小是 6
     * <p>
     * 0 1 2 3 4 5
     * [1 1 1 3 4 5]
     * <p>
     * [3 1 4 1 5 1]
     * 0->1
     * 1->3
     * 2->5
     * 3->0
     * 4->2
     * 5->4
     * 意思是说，做映射后，把位置 0 的元素安排到位置 1 上，把位置 1 安排到位置 3 上，位置 2 安排到位置 5 上，位置 3 安排到位置 0 上，位置 4 安排到位置 2 上，而位置 5 安排到位置 4 上。这样安排后，数组就变以了摆动数组。
     * <p>
     * 实际上，我们可以把三向切分的过程，和数组索引映射合并到一起完成。在程序里，我们定义映射后的数组为 a(i) = nums[2*i+1] % (n|1)，在三向切分的时候，对 a(i) 进行操作即可。
     * <p>
     * class Solution {
     * public:
     * void wiggleSort(vector<int>& nums) {
     * int n = nums.size();
     * std::nth_element(nums.begin(), nums.begin() + n/2, nums.end());
     * int mid = nums[n/2];
     * <p>
     * // 3-way-partion
     * int i = 0;
     * int j = 0;
     * int k = n - 1;
     * <p>
     * #define a(i) nums[(2*(i)+1)%(n|1)]
     * <p>
     * while (j <= k) {
     * if (a(j) > mid) {
     * swap(a(i), a(j));
     * ++i;
     * ++j;
     * } else if (a(j) < mid) {
     * swap(a(j), a(k));
     * --k;
     * } else {
     * ++j;
     * }
     * }
     * }
     * };
     *
     * @param args
     */

    public static void main(String[] args) {
        new code324_摆动排序2().wiggleSort(
                new int[]{
                        2, 1, 1, 2, 1, 3, 3, 3, 1, 3, 1, 3, 2
                }
        );
    }

    public void wiggleSort(int[] nums) {
        int end = nums.length - 1;
        for (int a = 1; a < nums.length && a <= end; a++) {
            if (nums[a] == nums[a - 1]) {
                while (end >= a) {
                    if (nums[end] == nums[a]) {
                        end--;
                    } else {
                        break;
                    }
                }
                exchange(nums, a, end);
                a--;
                continue;
            }
            end = nums.length - 1;
            if (a % 2 == 1) {
                if (nums[a] < nums[a - 1]) {
                    exchange(nums, a, a - 1);
                }
            } else {
                if (nums[a] > nums[a - 1]) {
                    exchange(nums, a, a - 1);
                }
            }
        }
        if (end != nums.length - 1) {
            int bigIndex = 0;
            int smallIndex = 0;
            while (end < nums.length - 1) {

            }
        }
    }

    private int findCanIndex(int[] nums, int start, int num, boolean isBig) {
        while (start < nums.length) {
            if (start % 2 == 0) {//低位
                if (isBig) { //高位上
                    if (nums[start] > num) {
                        if ((start == 0 || nums[start - 1] > num) && (start == nums.length - 1 || nums[start + 1] > num)) {
                            return start;
                        }
                    }
                } else {
                    if (nums[start] < num) {
                        if ((start == 0 || nums[start - 1] > num) && (start == nums.length - 1 || nums[start + 1] > num)) {
                            return start;
                        }
                    }
                }
            } else {//高位
                if (isBig) { //高位上
                    if (nums[start] > num) {
                        if ((nums[start - 1] < num) && (start == nums.length - 1 || nums[start + 1] < num)) {
                            return start;
                        }
                    }
                } else {
                    if (nums[start] < num) {
                        if ((nums[start - 1] < num) && (start == nums.length - 1 || nums[start + 1] < num)) {
                            return start;
                        }
                    }
                }
            }
            start++;
        }
        return start;
    }

    private void exchange(int[] nums, int indexA, int indexB) {
        int p = nums[indexB];
        nums[indexB] = nums[indexA];
        nums[indexA] = p;
    }

    /**
     * sort 排序直接通过
     * @param nums
     */
    public void wiggleSort2(int[] nums) {
        Arrays.sort(nums);
        int[] numstmp = Arrays.copyOf(nums, nums.length);
        int left = (nums.length + 1) / 2 - 1, right = nums.length - 1;
        int index = 0, mid = left;
        while (right > mid) {
            nums[index++] = numstmp[left--];
            nums[index++] = numstmp[right--];
        }
        if (nums.length % 2 == 1)
            nums[index] = numstmp[left];
    }
}
