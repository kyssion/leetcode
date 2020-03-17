package leetcode.num1_50;

/**
 * 将一个给定字符串根据给定的行数，以从上往下、从左到右进行 Z 字形排列。
 * <p>
 * 比如输入字符串为 "LEETCODEISHIRING" 行数为 3 时，排列如下：
 * <p>
 * L   C   I   R
 * E T O E S I I G
 * E   D   H   N
 * 之后，你的输出需要从左往右逐行读取，产生出一个新的字符串，比如："LCIRETOESIIGEDHN"。
 * <p>
 * 请你实现这个将字符串进行指定行数变换的函数：
 * <p>
 * string convert(string s, int numRows);
 * 示例 1:
 * <p>
 * 输入: s = "LEETCODEISHIRING", numRows = 3
 * 输出: "LCIRETOESIIGEDHN"
 * 示例 2:
 * <p>
 * 输入: s = "LEETCODEISHIRING", numRows = 4
 * 输出: "LDREOEIIECIHNTSG"
 * 解释:
 */
public class code6_z型变换 {

    public static void main(String[] args) {
        System.out.println(new code6_z型变换().convert("A", 1));
    }

    /**
     * 这一道问题的心得就是其实边界有的时候没有必要考虑的这么难
     *
     * @param s
     * @param numRows
     * @return
     */
    public String convert(String s, int numRows) {
        if (numRows == 1) {
            return s;
        }
        char[] items = s.toCharArray();
        char[] all = new char[items.length];
        int i = 0;
        int speed = numRows * 2 - 2;
        for (int a = 0; a < numRows; a++) {
            int index = a;
            int nextIndex = (numRows - a - 1) * 2;
            while (index < items.length) {
                all[i++] = items[index];
                if ((a > 0 && a < numRows - 1)
                        && (index + nextIndex < items.length)) {
                    all[i++] = items[index + nextIndex];
                }
                index += speed;
            }
        }
        return new String(all);
    }

    /**
     * 我的第二种写法,考虑先计算出边界
     * @param s
     * @param numRows
     * @return
     */
    public String convert2(String s, int numRows) {
        if (s.equals("") || numRows == 1) {
            return s;
        }
        char[] ca = new char[s.length()];
        char[] item = s.toCharArray();
        int length = numRows * 2 - 2;
        int index = 0;
        int line = s.length() % length == 0 ? s.length() / length : s.length() / length + 1;
        for (int a = 0; a < numRows; a++) {
            int speed = length - 2 * a;
            for (int b = 0; b < line; b++) {
                if (b * length + a < s.length()) {
                    ca[index] = item[b * length + a];
                    index++;
                }
                if (speed != 0 && (b * length + a + speed) % length != 0 && b * length + a + speed < s.length()) {
                    ca[index] = item[b * length + a + speed];
                    index++;
                }
            }
        }
        return new String(ca);
    }

    public String convert3(String s, int numRows) {
        if(numRows==1){
            return s;
        }
        char[] item = s.toCharArray();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getStartEndString(item,0,numRows));
        for (int a=1;a<numRows-1;a++){
            stringBuilder.append(getMiddleString(item,a,numRows));
        }
        stringBuilder.append(getStartEndString(item,numRows-1,numRows));
        return stringBuilder.toString();
    }

    public String getMiddleString(char[] item,int rot,int allLength){
        StringBuilder stringBuilder = new StringBuilder();
        int p = 0;
        int down = (allLength-1-rot)*2;
        int up = (rot)*2;
        while(rot<item.length){
            stringBuilder.append(item[rot]);
            if(p%2==0){
                rot=rot+down;
            }else{
                rot=rot+up;
            }
            p++;
        }
        return stringBuilder.toString();
    }
    public String getStartEndString(char[] item,int start,int length){
        StringBuilder stringBuilder = new StringBuilder();
        int next = length*2-2;
        while(start<item.length){
            stringBuilder.append(item[start]);
            start+=next;
        }
        return stringBuilder.toString();
    }
}
