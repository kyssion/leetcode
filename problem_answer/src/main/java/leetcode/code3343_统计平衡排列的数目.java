package leetcode;

public class code3343_统计平衡排列的数目 {
    public int countBalancedPermutations(String num) {
        int[] numMap = new int[10];
        int[][][] dp = new int[10][100][800]; // 用了 从 0-x的数字 , 长度是 y , 更新值为 z的 数量 0 为计算 -1 不
        for (int i = 0; i < num.length(); i++){
            numMap[num.charAt(i) - '0']++;
        }
        int all = 0;
        for (int a=0;a<numMap.length;a++){
            all+=a*numMap[a];
        }
        if(all%2!=0){
            return 0;
        }
        return getAns(numMap,9,all/2,num.length(),dp);
    }

    public  int getAns(int[] numMap, int startIndex , int toNum , int numLength, int[][][] dp){
        if(startIndex==0){
            return numLength>numMap[0]?-1:numLength-1;
        }
        for(int a=0;a<=numMap[startIndex];a++){
            int next = getAns(numMap,startIndex-1,toNum-a*startIndex,numLength-a,dp);

        }
        return 0 ;
    }
}
