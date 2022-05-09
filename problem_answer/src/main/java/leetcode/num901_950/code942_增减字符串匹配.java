package leetcode.num901_950;

import leetcode.util.ShowUtil;

public class code942_增减字符串匹配 {

    public static void main(String[] args) {
        ShowUtil.showArr(new code942_增减字符串匹配().diStringMatchV2("IIID"));
        ShowUtil.showArr(new code942_增减字符串匹配().diStringMatch("IIID"));

    }

    // 方法1 : 循环前遍历
    public int[] diStringMatch(String s) {
        int[] ans = new int[s.length() + 1];
        char[] charArr = s.toCharArray();
        int beforeI = 0;
        for (int i = 0; i < s.length(); i++) {
            switch (charArr[i]) {
                case 'I':
                    beforeI = i + 1;
                    ans[i + 1] = i + 1;
                    break;
                case 'D':
                    for (int j = i + 1; j > beforeI; j--) {
                        ans[j] = ans[j - 1];
                    }
                    ans[beforeI] = i + 1;
            }
        }
        return ans;
    }

    // 方法2 : o(n) - 确定旋转区间, 进行旋转
    public int[] diStringMatchV2(String s) {
        int[] ans = new int[s.length() + 1];
        char[] charArr = s.toCharArray();
        for (int i = 0; i < s.length(); i++) {
            ans[i + 1] = i + 1;
        }
        int startD = 0;
        int index = 0;
        while (index < s.length()) {
            if (charArr[index] == 'I') {
                rebuildArr(startD, index, ans);
                startD = index + 1;
            }
            index++;
        }
        rebuildArr(startD, index, ans);
        return ans;
    }

    public void rebuildArr(int start, int end, int[] arr) {
        while (start < end) {
            int b = arr[start];
            arr[start] = arr[end];
            arr[end] = b;
            start++;
            end--;
        }
    }

    // todo 方法3 : 取数字填充 其实这么思考, 如果当前是I 那么 前一个放入当前能放入的最小值一定的OK了 如果D那么迁移个数字一定是最大的那个
    public int[] diStringMatchV3(String s) {
        int[] ans = new int[s.length() + 1];
        char[] charArr = s.toCharArray();
        int mix = 0;
        int max = s.length();
        for (int i=0;i<s.length();i++){
            switch (charArr[i]){
                case 'I':
                    ans[i] = mix++;
                    break;
                case 'D':
                    ans[i] = max--;
                    break;
            }
        }
        ans[s.length()] = mix;
        return ans;
    }
}
