package new_leetcode;

public class code999_可以被一步捕获的棋子 {
    public int numRookCaptures(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == 'R') {
                    return findItem(i, j, board, 0, 1) + findItem(i, j, board, 1, 0) +
                            findItem(i, j, board, 0, -1) + findItem(i, j, board, -1, 0);
                }
            }
        }
        return 0;
    }

    public int findItem(int i, int j, char[][] board, int speedx, int speedY) {
        while (i >= 0 && i <= board.length && j >= 0 && j <= board[0].length) {
            if (board[i][j] == 'B') {
                return 0;
            }
            if (board[i][j] == 'p') {
                return 1;
            }
            i += speedx;
            j += speedY;
        }
        return 0;
    }
}
