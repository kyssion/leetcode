package leetcode.num1400_1500;

public class code1427_字符串的左右移 {

    // todo
    public static void main(String[] args) {
        System.out.println(new code1427_字符串的左右移().stringShift("abc",new int[][]{
                {1,1}
        }));
    }

    public String stringShift(String s, int[][] shift) {
        int index = 0;
        for (int i = 0; i < shift.length; i++) {
            int temp = 1;
            if (shift[i][0]==0){
                temp = -1;
            }
            index = index + temp*shift[i][1];
        }
        if(index < 0){
            String left = s.substring(-index);
            String right = s.substring(0, -index);
            return left + right;
        }
        String left = s.substring(s.length() - index);
        String right = s.substring(0, index+1);
        return left + right;
    }
}
