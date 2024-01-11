package leetcode.num2601_2650;

public class code2645_构造有效字符串的最少插入数 {


    // 动态规划 其实还能假设 如果只有a位置成功 , 那么
    public int addMinimumV5(String word){
        int[] dp = new int[word.length()];
        dp[0] = 2;
        for (int a=1;a<word.length();a++){
            if (word.charAt(a)-word.charAt(a-1)>0){
                dp[a] = dp[a-1]-1;
            }else{
                dp[a] = dp[a-1]+2;
            }
        }
        return dp[word.length()-1];
    }


    // todo 更加高端的编码
    // 其实也很好处理，当前字符小于等于前面字符说明它们一定不在同一组 abc\textit{abc}abc 中，只需要添置若干字符过渡这两者即可。例如 bbb 前面是 ccc，则需要在中间添置 aaa，又例如 bbb 前面是 bbb，则需要在中间添置 cacaca。
    //
    //以上两种情况可以用一个模型来表示，设当前字符是 xxx，前面字符是 yyy，那么需要添置的字符个数为 (x−y−1+3)mod  3(x - y - 1 + 3) \mod 3(x−y−1+3)mod3。其中 +3+3+3 再对 333 取模，可以应对 xxx 小于等于 yyy 的情况。
    //
    //最后还需要处理头尾两个字符，word[0]\textit{word}[0]word[0] 前面添置 word[0]−‘a′\textit{word}[0] - `a'word[0]−‘a
    //′
    //  个字符，word[n−1]\textit{word}[n - 1]word[n−1] 后面添置 ‘c′−word[n−1]`c' - \textit{word}[n - 1]‘c
    //′
    // −word[n−1] 个字符。两个可以合并为 word[0]−word[n−1]+2\textit{word}[0] - \textit{word}[n - 1] + 2word[0]−word[n−1]+2。
    public int addMinimumV4(String word) {
        int n = word.length();
        int res = word.charAt(0) - word.charAt(n - 1) + 2;
        for (int i = 1; i < n; i++) {
            res += (word.charAt(i) - word.charAt(i - 1) + 2) % 3;
        }
        return res;
    }


    // 做了一个编码
    public int addMinimumV3(String word) {
        word= word+"a";
        int res = word.charAt(0)-'a';
        for (int a=1;a<word.length();a++){
            int info = word.charAt(a)-word.charAt(a-1);
            // 编码特殊处理 情况列举
            // 1. b->c => 不需要 正数 1
            // 2. b->a => 需要+1 负数 1 *
            // 3. a->b => 不需要 正数 1
            // 4. a-c = 需要+1 正数 2
            // 5. c-> a = 不需要 负数 2
            // 6. c-> b = 需要+1 负数 1
            // 7  a->a b->b c->c 需要+2
            res =info==0?res+2: info == -1 || info == 2 ?res+1:res;
        }
        return res;
    }

    // 更快速度的写法
    public  int addMinimumV2(String word) {
        int baseIndex = 0;
        word= word+"a";
        char[] base = new char[]{'a','b','c'};
        int num = 0;
        int index = 0;
        while (index<word.length()){
            if (word.charAt(index)!=base[baseIndex]){
                num++;
            }else{
                index++;
            }
            baseIndex = baseIndex==2?0:baseIndex+1;
        }
        return num;
    }

    // 速度第二的写法
    public int addMinimum(String word) {
        word = word+"a";// 技巧加一个a 不用判断后续了
        int speed = 0;
        int index = 0;
        int addNum = 0;
        while(index< word.length()){
            switch (speed){
                case 0:
                    if (word.charAt(index)!='a'){
                        addNum++;
                    }else{
                        index++;
                    }
                    break;
                case 1:
                    if (word.charAt(index)!='b'){
                        addNum++;
                    }else{
                        index++;
                    }
                    break;
                case 2:
                    if (word.charAt(index)!='c'){
                        addNum++;
                    }else{
                        index++;
                    }
                    break;
            }
            speed = speed==2?0:speed+1;
        }
        return addNum;
    }

    public static void main(String[] args) {
        System.out.println(new code2645_构造有效字符串的最少插入数().addMinimumV3("aaa"));
    }
}
