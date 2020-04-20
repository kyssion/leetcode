package leetcode.num451_500;


public class code466_统计重复个数 {

    public static void main(String[] args) {
//        System.out.println(new code466_统计重复个数().getMaxRepetitions(
//                "acb",4,"ab",2
//        ));
//        System.out.println(new code466_统计重复个数().getMaxRepetitions(
//                "aaa",4,"aa",2
//        ));
//        System.out.println(new code466_统计重复个数().getMaxRepetitions(
//                "aa",6,"aaa",2
//        ));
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
        int[][] cycleFind = new int[s2.length()+1][s2.length()];
        int[] clun = new int[s2.length()+2];
        int index1= 0;
        int index2 = 0;
        int s1Cycle = 1;
        int s2Cycle = 0;
        int cycleStart = 0;
        int cycleEnd = 0;
        boolean nextUp = false;
        while(true){
            if(index1>=s1.length()){
                s1Cycle++;
                index1=0;
            }
            if(index2>=s2.length()){
                index2 = 0;
            }
            clun[s1Cycle] = s2Cycle;
            if(s1.charAt(index1)==s2.charAt(index2)){
                if(index2==s2.length()-1){
                    clun[s1Cycle] = ++s2Cycle;
                }
                if(cycleFind[index1][index2]==0){
                    cycleFind[index1][index2] = s1Cycle;
                }else{
                    cycleStart = cycleFind[index1][index2];
                    cycleEnd = s1Cycle;
                    break;
                }
                index2++;
            }
            index1++;
        }
        int sheng = n1-cycleStart+1;
        int cyc = sheng/(cycleEnd-cycleStart);
        int cycUp=clun[cycleEnd-1]-clun[cycleStart-1];
        int hasOther = sheng%(cycleEnd-cycleStart);
        int all = clun[cycleStart-1]+cycUp*cyc+(clun[cycleStart+hasOther-1]-clun[cycleStart-1]);
        return all/n2;
    }
}
