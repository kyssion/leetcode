package kyssion.leetcode;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Stack;

public class code71_简化路径 {
    public static void main(String[] args) {
        System.out.println(new code71_简化路径().simplifyPath(
                "/a/./b/../../c/"
        ));
    }

    public String simplifyPath(String path) {
        if (!path.endsWith("/")) {
            path += "/";
        }
        char[] arr = path.toCharArray();
        Deque<StringBuffer> stack = new LinkedList<>();
        int start = 0, end = 0;
        for (int a = 0; a < arr.length; a++) {
            if (arr[a] == '/') {
                String item = path.substring(start, end);
                if (item.equals("..") && stack.size() > 0) {
                    stack.removeLast();
                } else if (!item.equals("") && !item.equals(".") && !item.equals("..")) {
                    StringBuffer iii = new StringBuffer(item);
                    stack.addLast(iii);
                }
                start = a + 1;
                end = start;
                continue;
            }
            end++;
        }
        StringBuffer ret = new StringBuffer();
        while (stack.size() > 0) {
            StringBuffer item = stack.getFirst();
            ret.append("/").append(item);
            stack.removeFirst();
        }
        String i = ret.toString();
        return i.equals("") ? "/" : i;
    }
}
