package leetcode.num451_500;

import leetcode.num1100_1150.code1103_分糖果2;

public class code466_统计重复个数 {

    public static void main(String[] args) {
        System.out.println(new code466_统计重复个数().getMaxRepetitions(
                "abcd",4,"dcba",1
        ));
    }

    /**
     * 这题很有意思 , 思考一个循环节点的问题
     *
     * @param s1
     * @param n1
     * @param s2
     * @param n2
     * @return
     */
    public int getMaxRepetitions(String s1, int n1, String s2, int n2) {
        int[][] cycleFind = new int[s1.length()+1][s2.length()];
        int cycleNum = 1;
        int index1 = 0;
        int index2 = 0;
        int cycleStart = 0;
        int cycleEnd = 1;
        while(cycleNum<=s1.length()){
            while(index1<s1.length()&&index2<s2.length()){
                if(s1.charAt(index1)==s2.charAt(index2)){
                    if(cycleFind[cycleNum][index2]==0){
                        cycleFind[cycleNum][index2] = cycleNum;
                    }else{
                        cycleStart = cycleFind[cycleNum][index2];
                        cycleEnd = cycleNum;
                    }
                    index2++;
                }
                index1++;
            }

            if(index1>=s1.length()){
                cycleNum++;
                cycleEnd = cycleNum;
            }
        }
    }
}
