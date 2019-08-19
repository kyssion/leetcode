package kyssion.leetcode.num401_450;

public class code419_甲板上的战舰 {

    public static void main(String[] args) {
        System.out.println(new code419_甲板上的战舰().countBattleships2(
                new char[][]
                        {{'X','.','.','X'},{'.','.','.','X'},{'.','.','.','X'}}
        ));

        System.out.println(new code419_甲板上的战舰().countBattleships2(
                new char[][]
                        {{'X','.','X'}}
        ));
        System.out.println(new code419_甲板上的战舰().countBattleships2(
                new char[][]
                        {{'X'}}
        ));

    }

    /**
     * 很垃圾的写法
     * @param board
     * @return
     */
    public int countBattleships(char[][] board) {
        int line = 0;
        int row = 0;
        for (int a=0;a<board.length;a++){
            boolean isB = false;
            int lineNum = 0;
            for (int b=0;b<board[a].length;b++){
                if(board[a][b]=='X'){
                    if((a==0||board[a-1][b]!='X')&&(a==board.length-1||board[a+1][b]!='X')) {
                        if (!isB) {
                            isB = true;
                            lineNum++;
                        }
                    }
                }else{
                    isB = false;
                }
            }
            line+=lineNum;
        }
        int len = board[0].length;
        for (int a=0;a<len;a++){
            boolean isB = false;
            int rowNum = 0;
            for (int b = 0;b<board.length;b++){
                if(board[b][a]=='X'){
                    if((a==0||board[b][a-1]!='X')&&(a==len-1||board[b][a+1]!='X')) {
                        if (!isB) {
                            isB = true;
                            rowNum++;
                        }
                    }
                }else{
                    isB = false;
                }
            }
            row+=rowNum;
        }
        int delete = 0;
        for (int a=0;a<board.length;a++){
            for (int b=0;b<board[a].length;b++){
                if(board[a][b]=='X') {
                    boolean top = a == 0 || board[a - 1][b] != 'X';
                    boolean botton = a == board.length - 1 || board[a + 1][b] != 'X';
                    boolean left = b == 0 || board[a][b - 1] != 'X';
                    boolean right = b == board[a].length - 1 || board[a][b + 1] != 'X';
                    if (top && botton && left && right) {
                        delete++;
                    }
                }
            }
        }
        return line+row-delete;
    }


    /**
     * 其实道题能使用简单的算法就可以解决了
     *
     * @param board
     * @return
     */
    public int countBattleships2(char[][] board) {
        int length = 0;
        for(int a=0;a<board.length;a++){
            for(int b=0;b<board[a].length;b++){
                if(board[a][b]=='X') {
                    if ((a == 0 || board[a - 1][b] != 'X') && (b == 0 || board[a][b-1] != 'X') &&
                            (a == board.length - 1 || board[a + 1][b] != 'X')) {
                        length++;
                    }else if((a == 0 || board[a - 1][b] != 'X') && (b == 0 || board[a][b-1] != 'X') &&
                             (b == board[a].length - 1 || board[a][b + 1] != 'X')){
                        length++;
                    }else{
                    }
                }
            }
        }
        return length;
    }
}
