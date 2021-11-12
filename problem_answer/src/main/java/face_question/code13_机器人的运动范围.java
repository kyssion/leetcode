package face_question;

public class code13_机器人的运动范围 {

    public static void main(String[] args) {
        int m = 20;
        int n = 15;
        int[][] iii = new code13_机器人的运动范围().test(m,n,9);
        for (int a=0;a<m;a++){
            for(int b=0;b<n;b++){
                System.out.print(iii[a][b]+" ");
            }
            System.out.println();
        }
        m = 50;
        n = 50;
        iii = new code13_机器人的运动范围().test(m,n,15);
        for (int a=0;a<m;a++){
            for(int b=0;b<n;b++){
                System.out.print(iii[a][b]+" ");
            }
            System.out.println();
        }
    }


    public int[][] test(int m,int n ,int k){
        int key = 1;
        int[][] item = new int[m][n];
        for (int a=0;a<m;a++){
            if(a==0){
                for(int b=0;b<n;b++){
                    if(getAns(b)<=k){
                        item[a][b] = key;
                    }else{
                        break;
                    }
                }
            }else {
                for (int b = 0; b < n; b++) {
                    if (getAns(a) + getAns(b) <= k) {
                        if ((item[a - 1][b] == key) || b != 0 && item[a][b - 1] == key) {
                            item[a][b] = key;
                        }
                    }
                }
            }
        }
        return item;
    }

//
//  0 0 1
//  1 1 2
//  2 2 3
//  3 3 4
//  4
//  5
//  6
//  7

    class Solution {
        int m, n, k;
        boolean[][] visited;
        public int movingCount(int m, int n, int k) {
            this.m = m; this.n = n; this.k = k;
            this.visited = new boolean[m][n];
            return dfs(0, 0, 0, 0);
        }
        public int dfs(int i, int j, int si, int sj) {
            if(i >= m || j >= n || k < si + sj || visited[i][j]) return 0;
            visited[i][j] = true;
            return 1 + dfs(i + 1, j, (i + 1) % 10 != 0 ? si + 1 : si - 8, sj) + dfs(i, j + 1, si, (j + 1) % 10 != 0 ? sj + 1 : sj - 8);
        }
    }

    public int getAns(int a){
        return a>=10?a/10+a%10:a;
    }
}
