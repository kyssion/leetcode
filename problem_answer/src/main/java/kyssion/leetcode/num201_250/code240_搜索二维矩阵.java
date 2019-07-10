package kyssion.leetcode.num201_250;

public class code240_搜索二维矩阵 {

    public static void main(String[] args) {
//        int[][] iii = new int[][]{{1, 4, 7, 11, 15}, {2, 5, 8, 12, 19}, {3, 6, 9, 16, 22}, {10, 13, 14, 17, 24}, {18, 21, 23, 26, 30}
//        };
//        int[][] iii = new int[][]{
//                {1}, {2}, {3}, {4}, {5}, {6}, {7}, {8}
//        };
//        int[][] iii = new int[][]{
//                {1,2,3,4,5,6,7,8}
//        };
        int[][] iii = new int[][]{
                {1, 2, 3, 4, 5},
                {6, 7, 8, 9, 10},
                {11, 12, 13, 14, 15},
                {16, 17, 18, 19, 20},
                {21, 22, 23, 24, 25}
        };
        System.out.println(new code240_搜索二维矩阵().searchMatrix(
                iii, 15
        ));
    }

    public boolean searchMatrix(int[][] matrix, int target) {
        return absItem(target, matrix, 0, 0, matrix[0].length - 1, 0, matrix.length - 1, 0, matrix[0].length - 1, matrix.length - 1);
    }

    private boolean absItem(int target, int[][] matrix, int lt1, int lt2, int rt1, int rt2, int lb1, int lb2, int rb1, int rb2) {
        return true;
    }

    public boolean searchMatrix4(int[][] matrix, int target) {
        if (matrix.length == 0 || matrix[0].length == 0) {
            return false;
        }
        int l = matrix.length;
        int h = matrix[0].length;
        int length = h + l;
        int left = 0;
        int right = length - 1;
        while (left <= right) {
            int midle = (left + right) >> 1;
            int r = 0;
            int c = 0;
            if (midle >= h) {
                r = midle - h + 1;
                c = h - 1;
            } else {
                c = midle;
            }
            int maxItem = Integer.MIN_VALUE;
            int minItem = Integer.MAX_VALUE;
            while (r < l && c >= 0) {
                if (matrix[r][c] == target) {
                    return true;
                }
                maxItem = Math.max(maxItem, matrix[r][c]);
                minItem = Math.min(minItem, matrix[r][c]);
                r++;
                c--;
            }
            if (target > maxItem) {
                left = midle + 1;
            } else if (target < minItem) {
                right = midle - 1;
            }
        }
        return false;
    }

    /**
     * 思路还是有问题 ,
     *
     * @param matrix
     * @param target
     * @return
     */
    public boolean searchMatrix3(int[][] matrix, int target) {
        return getAns(matrix, 0, matrix.length - 1, 0, matrix[0].length - 1, target);
    }

    private boolean getAns(int[][] matrix, int xt, int xb, int yl, int yr, int target) {
        while (xt < xb && yl < yr) {
            int midlex = (xt + xb) >> 1;
            int midley = (yl + yr) >> 1;
            int item = matrix[midlex][midley];
            if (item > target) {
                return getAns(matrix, xt, midlex, yl, midley, target);
            } else if (item < target) {
                xt = midlex + 1;
                yl = midley + 1;
            } else {
                return true;
            }
        }
        int a = 0;
        while (a <= xb) {
            if (matrix[a][yl] == target) {
                return true;
            }
            a++;
        }
        a = 0;
        while (a <= yr) {
            if (matrix[xt][a] == target) {
                return true;
            }
            a++;
        }
        return false;
    }

    /**
     * 思路一使用 割图法,将一个矩形割成 正放型和长方型,正方形正常计算长方新继续隔 (求最大公约数的方法)
     *
     * @param matrix
     * @param startl
     * @param endl
     * @param startr
     * @param endr
     * @param target
     * @return
     */
    public boolean searchMatrixItem(int[][] matrix, int startl, int endl, int startr, int endr, int target) {
        int i = startl;
        int j = startr;
        while (startl < endl && startr < endr) {
            int midlel = (startl + endl) >> 1;
            int midler = (startr + endr) >> 1;
            int x = matrix[midlel][midler];
            if (x == target) {
                return true;
            } else if (x > target) {
                endl = midlel - 1;
                endr = midler - 1;
            } else {
                startl = midlel + 1;
                startr = midler + 1;
            }
        }
        for (int a = j; a <= endl; a++) {
            if (matrix[endl][a] == target) {
                return true;
            }
        }
        for (int a = i; a <= endr; a++) {
            if (matrix[a][endr] == target) {
                return true;
            }
        }
        return false;
    }

    public boolean ans(int[][] matrix, int x, int y, int h, int l, int target) {
        if (h > l) {
            return searchMatrixItem(matrix, x, x + l - 1, y, y + l - 1, target) ||
                    ans(matrix, x, y + l, h - l, l, target);
        } else if (h < l) {
            return searchMatrixItem(matrix, x, x + h - 1, y, y + h - 1, target) ||
                    ans(matrix, x + h, y, h, l - h, target);
        } else {
            return searchMatrixItem(matrix, x, x + h - 1, y, y + l - 1, target);
        }
    }

    public boolean searchMatrix2(int[][] matrix, int target) {
        return ans(matrix, 0, 0, matrix[0].length, matrix.length, target);
    }
}
