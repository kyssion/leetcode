package leetcode.num201_250;

public class code214_最短回文串 {

    public static void main(String[] args) {
        System.out.println(new code214_最短回文串().shortestPalindrome(
                "babbbabbaba"

        ));
        System.out.println(new code214_最短回文串().shortestPalindromeMe(
                "babbbabbaba"

        ));
    }

    /**
     * f(0) = 0
     * for(i = 1; i < n; i++)
     * {
     * t = f(i-1)
     * while(t > 0 && b[i] != b[t])
     * t = f(t-1)
     * if(b[i] == b[t]){
     * ++t
     * f(i) = t
     * }
     * }
     *
     * @param s
     * @return
     */
    public int[] createKMParr(String s) {
        int[] sum = new int[s.length()];
        for (int a = 1; a < s.length(); a++) {
            int before = sum[a - 1];
            while(before>0&&s.charAt(a)!=s.charAt(before)){
                before = sum[before-1];
            }
            if(s.charAt(a)==s.charAt(before)){
                before++;
            }
            sum[a] = before;
        }
        return sum;
    }

    /**
     * 我的kmp算法... ...
     *
     * @param s
     * @return
     */
    public String shortestPalindromeMe(String s) {
        char[] itemChars = s.toCharArray();
        if (itemChars.length <= 1) {
            return s;
        }
        int[] mapIndex = createKMParr(s);
        for (int a = 2; a < itemChars.length; a++) {
            if (itemChars[mapIndex[a - 1]] == itemChars[a - 1]) {
                mapIndex[a] = mapIndex[a - 1] + 1;
            } else {
                int index = mapIndex[mapIndex[a - 1]];
                while (true) {
                    if (index == 0) {
                        mapIndex[a] = itemChars[a - 1] == itemChars[0] ? 1 : 0;
                        break;
                    } else {
                        if (itemChars[index] == itemChars[a - 1]) {
                            mapIndex[a] = index + 1;
                            break;
                        } else {
                            index = mapIndex[index];
                        }
                    }
                }
            }
        }
        int end = itemChars.length - 1;
        int start = 0;
        while (end >= 0) {
            if (itemChars[end] == itemChars[start]) {
                end--;
                start++;
            } else {
                if (mapIndex[start] != start) {
                    start = mapIndex[start];
                } else {
                    start = 0;
                    end--;
                }
            }
        }
        String next = s.substring(start);
        return new StringBuilder(next).reverse() + s;
    }

    /**
     * kmp 倒置   确实可以解决的 , kmp算法其实就是解决了当前位置和最开始的位置有多少匹配
     *
     * @param s
     * @return
     */
    public String shortestPalindrome3(String s) {
        StringBuilder r = new StringBuilder(s).reverse();
        String str = s + "#" + r;
        int[] next = next(str);
        String prefix = r.substring(0, r.length() - next[str.length()]);
        return prefix + s;
    }

    private int[] next(String s) {
        int[] next = new int[s.length() + 1];
        next[0] = -1;
        int k = -1;
        int i = 1;
        while (i < next.length) {
            if (k == -1 || s.charAt(k) == s.charAt(i - 1)) {
                next[i++] = ++k;
            } else {
                k = next[k];
            }
        }
        return next;
    }

    /**
     * 玄学.....
     *
     * @param s
     * @return
     */
    public String shortestPalindrome(String s) {
        int n = s.length();
        int i = 0;
        for (int j = n - 1; j >= 0; j--) {
            if (s.charAt(i) == s.charAt(j)) {
                i++;
            }
        }
        if (i == n) {
            return s;
        }
        String remain_rev = new StringBuilder(s.substring(i, n)).reverse().toString();
        return remain_rev + shortestPalindrome(s.substring(0, i)) + s.substring(i);
    }

}
