package kyssion.leetcode.num1_50;

/**
 * 报数序列是一个整数序列，按照其中的整数的顺序进行报数，得到下一个数。其前五项如下：
 * <p>
 * 1.     1
 * 2.     11
 * 3.     21
 * 4.     1211
 * 5.     111221
 * 1 被读作  "one 1"  ("一个一") , 即 11。
 * 11 被读作 "two 1s" ("两个一"）, 即 21。
 * 21 被读作 "one 2",  "one 1" （"一个二" ,  "一个一") , 即 1211。
 * <p>
 * 给定一个正整数 n（1 ≤ n ≤ 30），输出报数序列的第 n 项。
 * <p>
 * 注意：整数顺序将表示为一个字符串。
 * <p>
 * <p>
 * <p>
 * 示例 1:
 * <p>
 * 输入: 1
 * 输出: "1"
 * 示例 2:
 * <p>
 * 输入: 4
 * 输出: "1211"
 */
public class code38_报数 {

    public static void main(String[] args) {
        System.out.println(new code38_报数().countAndSay(5));
    }

    static String[] map = new String[30];

    static {
        map[0] = "1";
        for (int a = 1; a < map.length; a++) {
            char[] item = map[a - 1].toCharArray();
            StringBuffer stringBuffer = new StringBuffer();
            char before = item[0];
            int index = 1;
            for (int b = 1; b < item.length; b++, index++) {
                if (item[b] != before) {
                    stringBuffer.append(index).append(before);
                    before = item[b];
                    index = 0;
                }
            }
            stringBuffer.append(index).append(before);
            map[a] = stringBuffer.toString();
        }
    }

    public String countAndSay(int n) {
        if (n == 0) {
            return "";
        }
        return create(n);
    }

    public String create(int n) {
        String s = "1";
        StringBuffer stringBuffer;
        for (int a = 1; a < n; a++) {
            int index = 1;
            char before = s.charAt(0);
            stringBuffer=new StringBuffer();
            for(int b=1;b<s.length();b++,index++){
                if(s.charAt(b)!=before){
                    stringBuffer.append(index).append(before);
                    index=0;
                    before=s.charAt(b);
                }
            }
            stringBuffer.append(index).append(before);
            s=stringBuffer.toString();
        }
        return s;
    }
}
