package kyssion.leetcode.num101_150;

public class code130_被围绕的区域 {

    public static void main(String[] args) {
        char[][] chars = new char[][]{
                {'O', 'X', 'X', 'O', 'X'},
                {'X', 'O', 'O', 'X', 'O'},
                {'X', 'O', 'X', 'O', 'X'},
                {'O', 'X', 'O', 'O', 'O'},
                {'X', 'X', 'O', 'X', 'O'}
        };
        new code130_被围绕的区域().solve(chars);
        System.out.println();
    }

    public void solve(char[][] board) {
        if (board == null || board.length == 0 || board[0].length == 0) {
            return;
        }
        for (int a = 0; a < board.length; a++) {
            ans(board, a, true);
        }
        for (int a = 0; a < board[0].length; a++) {
            ans(board, a, false);
        }

        for (int a = 0; a < board.length; a++) {
            for (int b = 0; b < board[a].length; b++) {
                if (board[a][b] == 'I') {
                    board[a][b] = 'O';
                }
            }
        }
    }

    private void ans(char[][] chars, int index, boolean isRow) {
        int start = 0;
        int end = isRow ? chars[0].length - 1 : chars.length - 1;
        while (start <= end) {
            if (isRow && chars[index][start] == 'X' ||
                    !isRow && chars[start][index] == 'X') {
                break;
            }
            start++;
        }

        while (end >= start) {
            if (isRow && chars[index][end] == 'X' ||
                    !isRow && chars[end][index] == 'X') {
                break;
            }
            end--;
        }
        start++;
        end--;
        while (start <= end) {
            if (isRow) {
                if (chars[index][start] == 'I') {
                    chars[index][start] = 'X';
                } else if (chars[index][start] == 'O') {
                    chars[index][start] = 'I';
                }
            } else {
                if (chars[start][index] == 'I') {
                    chars[start][index] = 'X';
                } else if (chars[start][index] == 'O') {
                    chars[start][index] = 'I';
                }
            }
            start++;
        }
    }
}
