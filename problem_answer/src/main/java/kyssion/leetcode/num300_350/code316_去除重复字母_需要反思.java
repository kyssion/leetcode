package kyssion.leetcode.num300_350;

import java.util.Arrays;
import java.util.Stack;

public class code316_去除重复字母_需要反思 {
    public static void main(String[] args) {
//        System.out.println(new code316_去除重复字母_需要反思().removeDuplicateLetters2(
//                "abcacadb"
//        ));
//        System.out.println(new code316_去除重复字母_需要反思().removeDuplicateLetters2(
//                "cbacdcbc"
//        ));
//        System.out.println(new code316_去除重复字母_需要反思().removeDuplicateLetters2(
//                "abcaaacadb"
//        ));
        System.out.println(new code316_去除重复字母_需要反思().removeDuplicateLetters2(
                "abacb"
        ));
    }


    /**
     * 递归加贪心
     * <p>
     * 这一版的思路其实是有漏洞的， 我的想法是选择一个最小的一个然后去寻找第二个最小的
     * <p>
     * 按照分治的想法 有一个漏洞的，就是cbacdcbc 数据通过不了
     *
     * @param s
     * @return
     */
    int[] selectMap;

    public String removeDuplicateLetters(String s) {
        selectMap = new int[26];
        Arrays.fill(selectMap, -1);
        return ans(s.toCharArray(), 0, s.length() - 1);
    }

    private String ans(char[] arr, int start, int end) {
        int minItemIndex = Integer.MAX_VALUE;
        char minItem = 'z' + 1;
        for (int a = start; a <= end; a++) {
            if (selectMap[arr[a] - 'a'] == -1 && minItem > arr[a]) {
                minItemIndex = a;
                minItem = arr[a];
            }
        }
        if (minItem == 'z' + 1) {
            return "";
        }
        selectMap[minItem - 'a'] = minItemIndex;
        String right = ans(arr, minItemIndex + 1, end);
        String left = ans(arr, start, minItemIndex - 1);
        return left + minItem + right;
    }

    /**
     * 第二种思路，其实观察题目发现他要求有序
     * <p>
     * 那么其实隐藏了一个条件，就是得到序列index 位置的值绝对是 index 位置（他之后最大匹配的值的最小序列）的最优
     * <p>
     * 这样用dp的思维就能解了
     * <p>
     * <p>
     * 思路是错误的 数据"abacb" 通过不了
     *
     * @param s
     * @return
     */
    public String removeDuplicateLetters2(String s) {
        int[] findNum = new int[s.length()];
        char[] arr = s.toCharArray();
        boolean[] map = new boolean[26];
        int all = 0;
        for (int a = arr.length - 1; a >= 0; a--) {
            if (a == arr.length - 1) {
                findNum[a] = 1;
                map[arr[a] - 'a'] = true;
                all++;
            } else {
                if (!map[arr[a] - 'a']) {
                    map[arr[a] - 'a'] = true;
                    findNum[a] = findNum[a + 1] + 1;
                    all++;
                } else {
                    findNum[a] = findNum[a + 1];
                }
            }
        }
        StringBuilder st = new StringBuilder();
        Arrays.fill(map, false);
        char[] speed = new char[s.length()];
        for (int a = 0, beforeEnd = 0; a < findNum.length - 1; a++) {
            if (!map[arr[a] - 'a'] && findNum[a] != findNum[a + 1]) {
                char item = arr[a];
                map[arr[a] - 'a'] = true;
                all--;
                int speedEnd = 0;
                for (int start = beforeEnd; start < a; start++) {
                    if (!map[arr[start] - 'a'] && arr[start] < item) {
                        while (speedEnd > 0 && speed[speedEnd - 1] > arr[start]) {
                            map[speed[speedEnd - 1] - 'a'] = false;
                            speedEnd--;
                        }
                        speed[speedEnd++] = arr[start];
                        map[arr[start] - 'a'] = true;
                    }
                }
                for (int start = 0; start < speedEnd; start++) {
                    st.append(speed[start]);
                    all--;
                }
                beforeEnd = a + 1;
                st.append(item);
            }
        }
        if (all != 0) {
            st.append(arr[arr.length - 1]);
        }
        return st.toString();
    }

    /**
     * 使用栈  其实感觉这个思路很正常，我觉得我的思维有点问题了
     * @param s
     * @return
     */
    public String removeDuplicateLetters3(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            Character c = s.charAt(i);
            if (stack.contains(c))
                continue;
            while (!stack.isEmpty() && stack.peek() > c && s.indexOf(stack.peek(), i) != -1)
                stack.pop();
            stack.push(c);
        }
        char chars[] = new char[stack.size()];
        for (int i = 0; i < stack.size(); i++) {
            chars[i] = stack.get(i);
        }
        return new String(chars);
    }

    public String removeDuplicateLetters4(String s) {
        int[] charCnt = new int[26];
        boolean[] visited = new boolean[26];

        char[] sc = s.toCharArray();
        int n = sc.length;

        for (int i = 0; i < n; i++) {
            charCnt[sc[i] - 'a']++;
        }

        Stack<Character> stack = new Stack<>();
        int finalLength = 0;

        for (int cnt : charCnt) {
            if (cnt > 0) {
                finalLength++;
            }
        }

        char[] res = new char[finalLength];
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);

            //重复的字符根据游标往后移动，数量减一
            if (visited[c - 'a']) {
                charCnt[c - 'a']--;
                continue;
            }

            //有小字符的且满足其前面的字符在小字符后还有同样字符的，则出栈
            while (!stack.isEmpty() && c < stack.peek() &&
                    charCnt[stack.peek() - 'a'] > 1 &&
                    !visited[c - 'a']) {
                Character pop = stack.pop();
                visited[pop - 'a'] = false;
                charCnt[pop - 'a']--;
            }

            stack.push(c);
            visited[c - 'a'] = true;
        }

        while (!stack.isEmpty()) {
            res[--finalLength] = stack.pop();
        }

        return String.valueOf(res);
    }
}
