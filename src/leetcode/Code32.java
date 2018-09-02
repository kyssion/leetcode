package leetcode;

public class Code32 {
    public static void main(String[] args) {
        System.out.println(new Code32().longestValidParentheses("(()(()"));
    }

    public int longestValidParentheses(String s) {
        char[] chars = s.toCharArray();
        int left = 0;
        int all = 0;
        int maxall = 0;
        int right=0;
        for (int a = 0; a < chars.length; a++) {
            if (chars[a] == '(') {
                left++;
                all++;
            }
            if (chars[a] == ')') {
                if (left - right < 0) {
                    left = 0;
                    maxall = Math.max(all, maxall);
                    all = 0;
                    right=0;
                } else {
                    right++;
                }
            }
            if (left -right==0) {
                maxall = Math.max(all, maxall);
            }
        }
        if(left>=right){
            maxall=Math.max(right,maxall);
        }
        return maxall;
    }
}
