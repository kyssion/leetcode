package leetcode;

public class Code36 {
    public boolean isValidSudoku(char[][] board) {
        return line(board)&&winer(board)&&block(board);
    }

    public boolean line(char[][] board){
        return true;
    }

    public boolean winer(char[][] board){
        return true;
    }

    public boolean block(char[][] board){
        return true;
    }
}
