package leetcode.num2501_2550;

public class code2511_最多可以摧毁的敌人城堡数目 {
    public static void main(String[] args) {
        System.out.println(new code2511_最多可以摧毁的敌人城堡数目().captureForts(
                new int[]{
                        1,0,0,-1,0,0,-1,0,0,1
                }
        ));
    }
    public int captureForts(int[] forts) {
        int i  = -1; // -1'
        int j = -1; // 1
        int maxInfo = 0;
        for (int a=0;a<forts.length;a++){
            if (forts[a]==-1){
                if (j != -1){
                  maxInfo =Math.max(a-j-1, maxInfo);
                  j =-1;
                }
                i = a;

            }
            if (forts[a]==1){
                if (i!=-1){
                    maxInfo = Math.max(a-i-1, maxInfo);
                    i = -1;
                }
                j = a;
            }
        }
        return maxInfo;
    }
}
