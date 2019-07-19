package kyssion.leetcode.num300_350;


public class code318_单词长度最大乘积 {

    public static void main(String[] args) {
        System.out.println(new code318_单词长度最大乘积().maxProduct(
                new String[]{
                        "a","ab","abc","d","cd","bcd","abcd"
                }
        ));
    }

    /**
     * 这题的关键是二进制优化
     * @param words
     * @return
     */
    public int maxProduct(String[] words) {
        int[] w = new int[words.length];
        for (int a = 0; a < words.length; a++) {
            w[a] = createInt(words[a].toCharArray());
        }
        int length = 0;
        for (int a = 0; a < w.length; a++) {
            for (int b = a + 1; b < w.length; b++) {
                if ((w[a] & w[b]) == 0) {
                    length = Math.max(length, words[a].length() * words[b].length());
                }
            }
        }
        return length;
    }

    private int createInt(char[] item) {
        int i = 0;
        for (int a = 0; a < item.length; a++) {
            int c = 1;
            int index = item[a] - 'a';
            for (int b = 0; b < index; b++) {
                c = c << 1;
            }
            if (( i & c) == 0) {
                i += c;
            }
        }
        return i;
    }
}
