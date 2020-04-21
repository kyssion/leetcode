package leetcode.num451_500;


public class code466_统计重复个数 {

    public static void main(String[] args) {
        //1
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

        System.out.println(
                new code466_统计重复个数().getMaxRepetitions(
                        "acbeab",8 ,"abe",2
                )
        );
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
    public int getMaxRepetitions(String s1, int n1, String s2, int n2){
        return 0;
    }
}
