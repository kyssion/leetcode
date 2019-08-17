package kyssion.leetcode.num401_450;

public class code419_甲板上的战舰 {

    public static void main(String[] args) {
        System.out.println(new code419_甲板上的战舰().countBattleships(
                new char[][]
                        {{'X','.','.','X'},{'.','.','.','X'},{'.','.','.','X'}}
        ));
    }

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
                }
            }
            row+=rowNum;
        }
        int delete = 0;
        for (int a=0;a<board.length;a++){
            for (int b=0;b<board[a].length;b++){
                boolean top = a==0||board[a-1][b]!='X';
                boolean botton = a==board.length-1||board[a+1][b]!='X';
                boolean left = b==0||board[a][b-1]!='X';
                boolean right = b==board[a].length-1||board[a][b+1]!='X';
                if(top&&botton&&left&&right){
                    delete++;
                }
            }
        }
        return line+row-delete;
    }
}
