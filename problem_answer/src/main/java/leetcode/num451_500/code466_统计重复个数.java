package leetcode.num451_500;


public class code466_统计重复个数 {

    public static void main(String[] args) {
        //2
        System.out.println(new code466_统计重复个数().getMaxRepetitions(
                "acb",4,"ab",2
        ));
        //3
        System.out.println(new code466_统计重复个数().getMaxRepetitions(
                "aaa",4,"aa",2
        ));
        //2
        System.out.println(new code466_统计重复个数().getMaxRepetitions(
                "aa",6,"aaa",2
        ));
        //1
        System.out.println(new code466_统计重复个数().getMaxRepetitions(
                "abcd",4,"dcba",1
        ));
        //4
        System.out.println(
                new code466_统计重复个数().getMaxRepetitions(
                        "acbeab",8 ,"abe",2
                )
        );
    }

    /**
     * 这题很有意思 , 思考一个循环节点的问题
     * 砖块的完美平铺
     * 其实思路已经想到了 , 但是技术还是没有提升 , 还是代码写的少
     *
     * @param s1
     * @param n1
     * @param s2
     * @param n2
     * @return
     */
    public int getMaxRepetitions(String s1, int n1, String s2, int n2){
        int[][] indexMap = new int[s1.length()][s2.length()];
        int i1=0,i2=0;
        int c1=1,c2=0;
        int cStart=0,cEnd=0;
        //找循环节点
        outer:
        while(c1<=s2.length()+1){
            while(i1<s1.length()){
                if(s1.charAt(i1)==s2.charAt(i2)) {
                    if (indexMap[i1][i2] != 0) {
                        cStart = indexMap[i1][i2];
                        cEnd = c1;
                        break outer;
                    }
                    indexMap[i1][i2] = c1;
                    i2=i2==s2.length()-1?0:i2+1;
                }
                i1++;
            }
            i1=0;
            c1++;
        }
        if(cStart==cEnd){
            return 0;
        }
        int[] cycNum= new int[cEnd+1];
        int start =1;
        i1=0;i2=0;
        c1=1;c2=0;
        while(start<=cEnd){
            cycNum[c1] = c2;
            if(i2>=s2.length()){
                c2++;
                cycNum[c1] = c2;
                i2=0;
            }
            if(i1>=s1.length()){
                start++;
                i1=0;
                c1++;
            }
            if(s1.charAt(i1)==s2.charAt(i2)){
                i2++;
            }
            i1++;
        }
        int end = n1-cStart;
        int cyc = end/(cEnd-cStart);
        int other = end%(cEnd-cStart);
        int up = cycNum[cEnd]-cycNum[cStart];
        int all = cycNum[cStart]+up*cyc+cycNum[cStart+other]-cycNum[cStart];
        return all/n2;
    }

    /**
     * 思路是一样的
     * @param s1
     * @param n1
     * @param s2
     * @param n2
     * @return
     */
    // 循环节
    public int getMaxRepetitions2(String s1, int n1, String s2, int n2) {
        if(s1.length() ==0 || s2.length()==0 || n1==0 || n2 ==0) return 0;
        char[] s1Chars = s1.toCharArray();
        char[] s2Chars = s2.toCharArray();
        int count = 0;
        int index = 0;
        int[] indexr = new int[s2Chars.length+1];
        int[] countr = new int[s2Chars.length+1];
        for(int i=0;i<n1;i++){
            for(int j = 0; j<s1Chars.length;j++){
                if(s1Chars[j] == s2Chars[index]) {
                    if(index == s2Chars.length -1) {
                        count++;
                        index = 0;
                    }else{
                        index++;
                    }
                }
            }
            countr[i] = count;
            indexr[i] = index;
            for (int k = 0; k < i; k++) {
                if (indexr[k] == index) {
                    int prev_count = countr[k];
                    int pattern_count = ((n1 - 1 - k) / (i - k))*(countr[i] - countr[k]);
                    int remain_count = countr[k + (n1 - 1 - k) % (i - k)] - countr[k];
                    return (prev_count + pattern_count + remain_count) / n2;
                }
            }
        }
        return countr[n1 - 1] / n2;
    }
}
