package leetcode.num251_300;

/**
 * 这道题看不懂
 */
public class code289_生命游戏_看不懂题 {

    class Solution {

        int x=0;
        int y = 0;

        public void gameOfLife(int[][] board) {
            if(x>=board.length){
                return;
            }
            if(y>=board[x].length){
                x++;
                y=0;
                gameOfLife(board);
            }else{
                boolean can = isLive(board);
                int a = x;
                int b = y;
                y++;
                gameOfLife(board);
                board[a][b] = can?1:0;
            }
        }

        private boolean isLive(int[][] board) {
            int all =  isAlive(x + 1, y, board) +
                    isAlive(x + 1, y + 1, board) +
                    isAlive(x + 1, y - 1, board) +
                    isAlive(x - 1, y, board) +
                    isAlive(x - 1, y + 1, board) +
                    isAlive(x - 1, y - 1, board) +
                    isAlive(x, y + 1, board) +
                    isAlive(x, y - 1, board);
            if(board[x][y]==0&&all==3||board[x][y]==1&&(all==2||all==3)){
                return true;
            }else{
                return false;
            }
        }

        /*
         * 返回board[y][x]是否存活，越界返回0，视为死亡
         * */
        private int isAlive(int x, int y, int[][] board) {
            if (x < 0 || x >= board.length) return 0;
            if (y < 0 || y >= board[x].length) return 0;
            return board[y][x];
        }
    }

    int x = 0;
    int y = 0;
    private int xlength = 0;
    private int ylength = 0;

    public void gameOfLife(int[][] board) {
        if (xlength == 0) {
            ylength = board.length;
            if (ylength == 0) return;
            xlength = board[0].length;
            if (xlength == 0) return;
        }
        int newstatus = check(x, y, board);
        int curx = x;
        int cury = y;
        if (++x == xlength) {
            x = 0;
            y++;
        }
        if (y != ylength) gameOfLife(board);
        board[cury][curx] = newstatus;
    }

    /*
     * 返回board[y][x]的新值
     * */
    private int check(int x, int y, int[][] board) {
        int aliveSurround = countAlive(x, y, board);
        if (board[y][x] == 1) {
            if (aliveSurround < 2 || aliveSurround > 3) return 0;
            else return 1;
        } else {
            if (3 == aliveSurround) return 1;
            else return 0;
        }
    }

    /*
     * 返回board[y][x]附近活细胞数量
     * */
    private int countAlive(int x, int y, int[][] board) {
        return isAlive(x + 1, y, board) +
                isAlive(x + 1, y + 1, board) +
                isAlive(x + 1, y - 1, board) +
                isAlive(x - 1, y, board) +
                isAlive(x - 1, y + 1, board) +
                isAlive(x - 1, y - 1, board) +
                isAlive(x, y + 1, board) +
                isAlive(x, y - 1, board);
    }

    /*
     * 返回board[y][x]是否存活，越界返回0，视为死亡
     * */
    private int isAlive(int x, int y, int[][] board) {
        if (x < 0 || x >= xlength) return 0;
        if (y < 0 || y >= ylength) return 0;
        return board[y][x];
    }
}
