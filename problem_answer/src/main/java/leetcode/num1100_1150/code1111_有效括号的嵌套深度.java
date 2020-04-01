package leetcode.num1100_1150;

public class code1111_有效括号的嵌套深度 {

    public static void main(String[] args) {
        System.out.println(new code1111_有效括号的嵌套深度().maxDepthAfterSplit(
                "()(())()"
        ));
    }

    /**
     * 其实可以找规律的 -> 这个想法很牛逼的 啊 , 没想到 TODO
     * @param seq
     * @return
     */
    public int[] maxDepthAfterSplit2(String seq) {
        int len = seq.length();
        char[] input = seq.toCharArray();
        int[] result = new int[len];

        for (int i = 0; i < len; ++i)
            result[i] = input[i] == '(' ? i & 1 : (1 - i & 1);

        return result;
    }
    public int[] maxDepthAfterSplit(String seq) {
        char[] seqChar = seq.toCharArray();
        int aLength = 0;
        int bLength = 0;
        int[] ans = new int[seqChar.length];
        for (int a=0;a<seqChar.length;a++){
            if(seqChar[a]=='('){
                if(aLength<=bLength){
                    ans[a] = 0;
                    aLength++;
                }else{
                    ans[a] = 1;
                    bLength++;
                }
            }else{
                if(aLength!=0){
                    aLength--;
                    ans[a]=0;
                }else{
                    bLength--;
                    ans[a]=1;
                }
            }
        }
        return ans;
    }
}
