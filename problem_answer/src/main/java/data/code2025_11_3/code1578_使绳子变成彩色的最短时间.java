package data.code2025_11_3;

public class code1578_使绳子变成彩色的最短时间 {
    public static void main(String[] args) {
        System.out.println(new code1578_使绳子变成彩色的最短时间().minCost(
                "abaac",new int[]{1,2,3,4,5}
        ));
    }
    public int minCost(String colors, int[] neededTime) {
        char[] itemArr = colors.toCharArray();
        int left =0;
        int right =0;
        int ans = 0;
        while(right < itemArr.length){
            while(right<itemArr.length&&itemArr[left]==itemArr[right]){
                right++;
            }
            int all = 0;
            int min =0;
            for(int i=left; i<right; i++){
                all+=neededTime[i];
                min = Math.max(neededTime[i],min);
            }
            ans = ans + all-min;
            left = right;
        }
        return ans;
    }


    public int countUnguarded(int m, int n, int[][] guards, int[][] walls) {
        int[][] status = new int[m][n];
        for (int[] guard : guards) {
            status[guard[0]][guard[1]] = status[guard[0]][guard[1]] & 1;
        }
        for (int[] wall : walls) {
            status[wall[0]][wall[1]] = status[wall[0]][wall[1]] & 2;
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

            }
        }
        return 0;
    }
}
