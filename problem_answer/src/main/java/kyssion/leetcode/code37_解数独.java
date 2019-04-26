package kyssion.leetcode;

/**
 * 编写一个程序，通过已填充的空格来解决数独问题。
 * <p>
 * 一个数独的解法需遵循如下规则：
 * <p>
 * 数字 1-9 在每一行只能出现一次。
 * 数字 1-9 在每一列只能出现一次。
 * 数字 1-9 在每一个以粗实线分隔的 3x3 宫内只能出现一次。
 * 空白格用 '.' 表示。
 * <p>
 * <p>
 * <p>
 * 一个数独。
 * <p>
 * <p>
 * <p>
 * 答案被标成红色。
 * <p>
 * Note:
 * <p>
 * 给定的数独序列只包含数字 1-9 和字符 '.' 。
 * 你可以假设给定的数独只有唯一解。
 * 给定数独永远是 9x9 形式的。
 */
public class code37_解数独 {
    boolean[][] row = new boolean[9][9];
    boolean[][] col = new boolean[9][9];
    boolean[][] block = new boolean[9][9];

    public void solveSudoku(char[][] board) {
        for (int a = 0; a < 9; a++) {
            int num = -1;
            for (int b = 0; b < 9; b++) {
                num = board[a][b] - '1';
                row[a][num] = col[b][num] = block[a / 3 + b / 3][num] = true;
            }
        }
        ans(board, 0, 0);
    }

    public boolean ans(char[][] board, int rowIndex, int colIndex) {
        if (rowIndex >= 9) {
            return true;
        }
        int blockIndex = rowIndex / 3 + colIndex / 3;
        for (int a = 0; a < 9; a++) {
            for (int b = 0; b < 9; b++) {
                if (board[a][b] == '.') {
                    for (int c = 0; c < 9; c++) {
                        if (!(row[a][c] && col[b][c] && block[a / 3 + b / 3][c])) {
                            row[a][c] = col[b][c] = block[a / 3 + b / 3][c]=true;
                            board[a][b]= (char) ('0'+ c);

                        }
                    }
                }
            }
        }
        return true;
    }
}
