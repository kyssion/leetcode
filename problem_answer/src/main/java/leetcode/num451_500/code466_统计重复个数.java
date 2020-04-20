package leetcode.num451_500;

public class code466_统计重复个数 {
    /**
     * 这一题感觉就是为了出题和出题的感觉
     * 找到 s1 通过操作可以无交叉(s1 匹配到 s2 之后没有任何办法再匹配 s2 任何字符了) 匹配s2 的长度 , 并且记录之前s1 长度下能匹配
     * s2 的最大长度. 直到 s1 完全匹配(无冗余)
     *
     *
     * @param s1
     * @param n1
     * @param s2
     * @param n2
     * @return
     */
    public int getMaxRepetitions(String s1, int n1, String s2, int n2) {
        //记录s1 循环几次可以匹配的最大s2 长度 , 直到 s1 s2 完全匹配
        int[] findList = new int[100];
        int s1Index = 0;
        int s1Speed = 0;
        int s2Speed = 0;
        int s2Index = 0;
        while(s1Speed<=100){
            while(s1Index<s1.length()&&s2Index<s2.length()){
                if(s1.charAt(s1Index)==s2.charAt(s2Index)){
                    s2Index++;
                }
                s1Index++;
            }
            if(s2Index==s2.length()){
                s2Speed++;
                s2Index = 0;
                findList[s1Speed] = s2Speed;
                boolean find = false;
                while(s1Index<s1.length()&&s2Index<s2.length()){
                    if(s1.charAt(s1Index)==s2.charAt(s2Index)){
                        s2Index++;
                        find = true;
                    }
                    s1Index++;
                }
                if(!find){
                    break;
                }
            }
            if(s1Index>=s1.length()){
                s1Speed++;
                s1Index=0;
            }
        }
        if(s1Speed==0||s1Speed>100){
            return 0;
        }
        int p = n1/(s1Speed+1);//完全匹配的循环次数
        int q = n1%(s1Speed+1);//剩余次数
        int w = p*findList[s1Speed]+findList[q];//n2 最大数量
        return w/n2;//S2 的 M 最大数量
    }
}
